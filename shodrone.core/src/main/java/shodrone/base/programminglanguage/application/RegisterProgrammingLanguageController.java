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
import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.user_management.domain.Roles;
import shodrone.base.utils.FQClassName;

@UseCaseController
public class RegisterProgrammingLanguageController {
	private final AuthorizationService authorizationService = AuthzRegistry.authorizationService();
	private final ProgrammingLanguageRepository repository = PersistenceContext.repositories().programmingLanguages();

	/**
	 * Registers a plugin.
	 *
	 * @param name
	 * @param version
	 * @param fqClassName
	 *
	 * @return
	 */
	public ProgrammingLanguage registerProgrammingLanguage(Designation name, LanguageVersion version, FQClassName fqClassName) {
		authorizationService.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH);

		final var programmingLanguage = new ProgrammingLanguage(name, version, fqClassName);

		return repository.save(programmingLanguage);
	}
}
