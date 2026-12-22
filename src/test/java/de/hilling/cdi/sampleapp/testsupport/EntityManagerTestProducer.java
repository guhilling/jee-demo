package de.hilling.cdi.sampleapp.testsupport;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Makes the {@link EntityManager} of the test unit injectable with {@code @Inject} in the tests.
 * <p>
 *     cdi-test fills {@link PersistenceContext} fields itself, such as the one in
 *     {@link de.hilling.cdi.sampleapp.service.BookService}. Without {@code unitName} it uses the unit named
 *     {@code cdi-test} from the test persistence.xml. This producer field is only needed for {@code @Inject}.
 * </p>
 */
@ApplicationScoped
public class EntityManagerTestProducer {

    @Produces
    @PersistenceContext
    private EntityManager entityManager;
}
