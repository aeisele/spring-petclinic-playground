/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.system;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
class WelcomeController {

	private final Environment environment;
	private final ApplicationContext contxt;
	private final MyComponent myComponent;
	private final int myValue;
	private final String stringFromConfig;
	private final String composite;
	private final String withFallback;
	private final String strangeFallback;
	@PersistenceContext
	private final EntityManager entityManager;

	WelcomeController(Environment environment,
					  ApplicationContext contxt,
					  MyComponent myComponent,
					  @Value("${myValue}") int myValue,
					  @Value("${custom.config.str-list[0]}")String stringFromConfig,
					  @Value("${myValue} - ${my.prop.[0].[0]}") String composite,
					  @Value("${unavailable:false}") String withFallback,
					  @Value("${doesNotExist:{bracedValue}}") String strangeFallback,
					  EntityManager entityManager) {
		this.environment = environment;
		this.contxt = contxt;
		this.myComponent = myComponent;
		this.myValue = myValue;
		this.stringFromConfig = stringFromConfig;
		this.composite = composite;
		this.withFallback = withFallback;
		this.strangeFallback = strangeFallback;
		this.entityManager = entityManager;
	}

	@GetMapping("/")
	public String welcome() {
		return "welcome";
	}

}
