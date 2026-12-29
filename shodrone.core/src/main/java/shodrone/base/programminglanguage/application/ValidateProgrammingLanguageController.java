/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package shodrone.base.programminglanguage.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import lombok.extern.slf4j.Slf4j;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.user_management.domain.Roles;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Paulo Gandra de Sousa 2024.04.30
 */
@UseCaseController
@Slf4j
public class ValidateProgrammingLanguageController {

	private final AuthorizationService authz = AuthzRegistry.authorizationService();
	private final ProgrammingLanguageRepository languageRepository = PersistenceContext.repositories().programmingLanguages();

	public Iterable<ProgrammingLanguage> getAllProgrammingLanguages() {
		authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH);

		// get all programming languages
		return languageRepository.findAll();
	}

	public List<String> validateDroneLanguage(Long languageID, final String filename) throws IOException {
		authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH);

		InputStream content = null;
		List<String> errors;
		try {
			// get the content of the file to import
			content = inputStreamFromResourceOrFile(filename);

			final var plugin = languageRepository.findProgrammingLanguageByID(languageID);

			// load the plugin
			final var validator = plugin.buildValidator();

			// parse the content
			errors = validator.validateProgrammingLanguageInput(content);

		} finally {
			if (content != null) {
				try {
					content.close();
				} catch (final IOException e) {
					log.error("Error closing the file {}", filename);
				}
			}
		}

		return errors;
	}

	private InputStream inputStreamFromResourceOrFile(final String filename) throws FileNotFoundException {
		InputStream content;
		final var classLoader = this.getClass().getClassLoader();
		final var resource = classLoader.getResource(filename);
		if (resource != null) {
			final var file = new File(resource.getFile());
			content = new FileInputStream(file);
		} else {
			content = new FileInputStream(filename);
		}
		return content;
	}
}
