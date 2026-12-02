/**
 * Copyright (c) 2012 - 2026 Data In Motion and others.
 * All rights reserved.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     Data In Motion - initial API and implementation
 */
package org.eclipse.fennec.event.atlas.publication.dcat;

import java.util.List;

import org.eclipse.fennec.event.atlas.model.deployment.DcatPublication;

import dcat.DcatResource;
import foaf.Agent;
import foaf.FoafFactory;
import rdf.PlainLiteral;
import rdf.RdfFactory;
import vcard.Organization;
import vcard.VcardFactory;

/**
 * The product-independent half of the DCAT mapping: everything that turns a
 * {@link DcatPublication} declaration into the statements every published resource carries,
 * whatever kind of thing is being published.
 * <p>
 * <b>This class is deliberately separate from {@link DcatMapper}, and knows nothing about the
 * Event Atlas.</b> Its twin lives in {@code org.eclipse.fennec.data.atlas.publication.dcat}, where
 * the same rules are applied to a {@code DataAtlasService}. If the two publication models are ever
 * extracted into one shared model - AP-UDP-9 merges the configuration models, which is the likely
 * occasion - this file is what moves with it, and that is why it holds no plan building.
 * <p>
 * One rule governs all of it: <b>derive by default, override explicitly</b>. A value declared on
 * the publication wins; otherwise the published element's own name or description is used; what
 * can be neither derived nor declared is a collected problem rather than a portal-side rejection
 * at runtime.
 * <p>
 * Known divergence from the data.atlas twin, to reconcile on a merge: that one takes a third
 * description fallback, the GenModel documentation annotation of the provider's model type. There
 * is no model type behind an interface or a dataset here, so this one stops at two. A merged
 * version should take a fallback chain rather than fixed arguments.
 */
final class DcatResourceMetadata {

	private DcatResourceMetadata() {
	}

	/**
	 * Applies title, description, publisher, rights holder and contact point to a resource.
	 *
	 * @param resource    the DCAT resource being built
	 * @param publication the declaration governing it
	 * @param name        the published element's own name, the title fallback
	 * @param description the published element's own description, the description fallback
	 * @param where       how to name the element in a problem message
	 * @param problems    collects what cannot be satisfied; the caller decides what to skip
	 */
	static void apply(DcatResource resource, DcatPublication publication, String name, String description,
			String where, List<String> problems) {
		String language = language(publication);

		String title = firstNonBlank(publication.getTitle(), name);
		if (title == null) {
			problems.add(where + ": no title - the publication declares none and the element has no name");
		} else {
			resource.getTitle().add(literal(title, language));
		}

		String effectiveDescription = firstNonBlank(publication.getDescription(), description);
		if (effectiveDescription == null) {
			problems.add(where + ": no description - neither the publication nor the element declares one");
		} else {
			resource.getDescription().add(literal(effectiveDescription, language));
		}

		String publisherName = blankToNull(publication.getPublisherName());
		if (publisherName == null) {
			problems.add(where + ": publication '" + publication.getId() + "' declares no publisherName - the "
					+ "portal requires a publisher and it cannot be derived");
		} else {
			resource.setPublisher(agent(publisherName, publication.getPublisherUri(), language));
		}

		String rightsHolderName = blankToNull(publication.getRightsHolderName());
		if (rightsHolderName != null) {
			resource.setRightsHolder(agent(rightsHolderName, publication.getRightsHolderUri(), language));
		}

		Organization contact = contactPoint(publication);
		if (contact != null) {
			resource.getContactPoint().add(contact);
		}
	}

	private static Agent agent(String name, String uri, String language) {
		Agent agent = FoafFactory.eINSTANCE.createAgent();
		agent.getName().add(literal(name, language));
		String about = blankToNull(uri);
		if (about != null) {
			agent.setAbout(about);
		}
		return agent;
	}

	/**
	 * The {@code dcat:contactPoint} of a publication as a {@code vcard:Organization}, or
	 * {@code null} when it declares none of name, e-mail and URL. A plain e-mail address becomes a
	 * {@code mailto:} IRI, because the portal refuses a bare address.
	 */
	static Organization contactPoint(DcatPublication publication) {
		String name = blankToNull(publication.getContactName());
		String email = blankToNull(publication.getContactEmail());
		String url = blankToNull(publication.getContactUrl());
		if (name == null && email == null && url == null) {
			return null;
		}
		Organization contact = VcardFactory.eINSTANCE.createOrganization();
		contact.setFn(name);
		if (email != null) {
			contact.getHasEmail().add(email.regionMatches(true, 0, "mailto:", 0, 7) ? email : "mailto:" + email);
		}
		if (url != null) {
			contact.getHasURL().add(url);
		}
		return contact;
	}

	/** The DCAT identifier of a published element: the declared override, else its own id. */
	static String identifier(DcatPublication publication, String elementId) {
		String declared = publication == null ? null : blankToNull(publication.getIdentifier());
		return declared != null ? declared : elementId;
	}

	static String language(DcatPublication publication) {
		String language = blankToNull(publication.getLanguage());
		return language == null ? "en" : language;
	}

	static PlainLiteral literal(String value, String language) {
		PlainLiteral literal = RdfFactory.eINSTANCE.createPlainLiteral();
		literal.setValue(value);
		literal.setLang(language);
		return literal;
	}

	static String firstNonBlank(String... values) {
		for (String value : values) {
			String trimmed = blankToNull(value);
			if (trimmed != null) {
				return trimmed;
			}
		}
		return null;
	}

	static String blankToNull(String value) {
		return value == null || value.isBlank() ? null : value.trim();
	}
}
