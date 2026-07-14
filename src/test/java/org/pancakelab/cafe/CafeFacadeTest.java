package org.pancakelab.cafe;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.pancakelab.cafe.api.ApiResponse;
import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.api.dto.CookOrderDTO;
import org.pancakelab.cafe.api.dto.CreateUserDTO;
import org.pancakelab.cafe.api.dto.DeliveryDTO;
import org.pancakelab.cafe.api.dto.IngredientDTO;
import org.pancakelab.cafe.api.dto.MenuDTO;
import org.pancakelab.cafe.api.dto.OrderDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.api.dto.RoleDTO;
import org.pancakelab.cafe.api.dto.SignInDTO;
import org.pancakelab.cafe.api.dto.UserDTO;
import org.pancakelab.cafe.domain.order.Ingredient;

/**
 * This test class is a facade test that covers the entire flow of the application, including user registration,
 *  order creation, pancake and ingredient management, order confirmation, and delivery. It uses JUnit 5 for testing
 *  and ensures that each step in the process behaves as expected.
 */
// I generated this class by AI tool
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CafeFacadeTest {

    private final CafeFacade facade = new CafeFacade();

    private final AtomicInteger usernameSequence = new AtomicInteger();

    @Test
    @Order(10)
    public void GivenAdminUser_WhenCreatingDiscipleUser_ThenShouldSignIn_Test() {
        final String username = "user";
        final String password = "12345678";
        final CreateUserDTO createUserDTO = new CreateUserDTO("Disciple", username, password, RoleDTO.DISCIPLE);
        final ApiResponse<?> createResponse = facade.userAPI().create(createUserDTO);

        Assertions.assertEquals(true, createResponse.isSuccess());

        final ApiResponse<UserDTO> signInResponse = facade.userAPI().signIn(new SignInDTO(username, password));
        Assertions.assertEquals(true, signInResponse.isSuccess());
        final UserDTO userDTO = signInResponse.getBody();
        Assertions.assertNotNull(userDTO);
        Assertions.assertNotNull(userDTO.id());
    }

    // ---------------------------------------------------------------------
    // OrderAPI
    // ---------------------------------------------------------------------

    @Test
    @Order(20)
    public void GivenCafe_WhenRequestingMenu_ThenShouldReturnPancakesAndIngredients_Test() {
        final ApiResponse<MenuDTO> response = facade.orderAPI().menu();

        Assertions.assertEquals(true, response.isSuccess());
        final MenuDTO menu = response.getBody();
        Assertions.assertNotNull(menu);
        Assertions.assertFalse(menu.pancakes().isEmpty());
        Assertions.assertFalse(menu.ingredients().isEmpty());
    }

    @Test
    @Order(30)
    public void GivenDiscipleUser_WhenCreatingOrder_ThenShouldReturnDraftOrder_Test() {
        final UserDTO user = registerDisciple();
        final AddressDTO address = new AddressDTO(10, 20);

        final ApiResponse<OrderDTO> response = facade.orderAPI().create(user, address);

        Assertions.assertEquals(true, response.isSuccess());
        final OrderDTO order = response.getBody();
        Assertions.assertNotNull(order);
        Assertions.assertNotNull(order.id());
        Assertions.assertEquals(OrderDTO.StatusDTO.DRAFT, order.status());
    }

    @Test
    @Order(40)
    public void GivenDraftOrder_WhenAddingPancake_ThenShouldContainPancakeDetail_Test() {
        final OrderDTO order = createDraftOrder();
        final PancakeDTO pancake = firstMenuPancake();

        final ApiResponse<OrderDTO> response = facade.orderAPI().addPancake(order, pancake, 2);

        Assertions.assertEquals(true, response.isSuccess());
        final OrderDTO modified = response.getBody();
        Assertions.assertNotNull(modified);
        Assertions.assertEquals(1, modified.details().size());
        Assertions.assertEquals(2, modified.details().get(0).quantity());
    }

    @Test
    @Order(50)
    public void GivenPancake_WhenAddingIngredient_ThenShouldContainIngredient_Test() {
        final Map<Ingredient, Integer> ingredients = new HashMap<>();
        final PancakeDTO pancake = new PancakeDTO(1L, "Test Pancake", null, ingredients);
        final IngredientDTO ingredient = new IngredientDTO(Ingredient.MILK_CHOCOLATE.name(),
                Ingredient.MILK_CHOCOLATE.getDisplayName());

        final ApiResponse<PancakeDTO> response = facade.orderAPI().addIngredient(pancake, ingredient);

        Assertions.assertEquals(true, response.isSuccess());
        final PancakeDTO modified = response.getBody();
        Assertions.assertNotNull(modified);
        Assertions.assertTrue(modified.ingredients().containsKey(Ingredient.MILK_CHOCOLATE));
    }

    @Test
    @Order(51)
    public void GivenPancakeWithMilkChocolate_WhenAddingDarkChocolate_ThenShouldFailValidation_Test() {
        final PancakeDTO pancake = pancakeWith(Ingredient.MILK_CHOCOLATE);

        final ApiResponse<PancakeDTO> response = facade.orderAPI().addIngredient(pancake, ingredientDTO(Ingredient.DARK_CHOCOLATE));

        assertValidationError(response, "pancake");
    }

    @Test
    @Order(52)
    public void GivenPancakeWithDarkChocolate_WhenAddingMilkChocolate_ThenShouldFailValidation_Test() {
        final PancakeDTO pancake = pancakeWith(Ingredient.DARK_CHOCOLATE);

        final ApiResponse<PancakeDTO> response = facade.orderAPI().addIngredient(pancake, ingredientDTO(Ingredient.MILK_CHOCOLATE));

        assertValidationError(response, "pancake");
    }

    @Test
    @Order(53)
    public void GivenPancakeWithoutChocolate_WhenAddingHazelnuts_ThenShouldFailValidation_Test() {
        final PancakeDTO pancake = pancakeWith();

        final ApiResponse<PancakeDTO> response = facade.orderAPI().addIngredient(pancake, ingredientDTO(Ingredient.HAZELNUTS));

        assertValidationError(response, "pancake");
    }

    @Test
    @Order(54)
    public void GivenPancakeWithMilkChocolate_WhenAddingWhippedCream_ThenShouldFailValidation_Test() {
        final PancakeDTO pancake = pancakeWith(Ingredient.MILK_CHOCOLATE);

        final ApiResponse<PancakeDTO> response = facade.orderAPI().addIngredient(pancake, ingredientDTO(Ingredient.WHIPPED_CREAM));

        assertValidationError(response, "pancake");
    }

    @Test
    @Order(55)
    public void GivenPancakeWithoutDarkChocolate_WhenAddingWhippedCream_ThenShouldFailValidation_Test() {
        final PancakeDTO pancake = pancakeWith();

        final ApiResponse<PancakeDTO> response = facade.orderAPI().addIngredient(pancake, ingredientDTO(Ingredient.WHIPPED_CREAM));

        assertValidationError(response, "pancake");
    }

    @Test
    @Order(60)
    public void GivenDraftOrder_WhenConfirming_ThenShouldReturnConfirmedOrder_Test() {
        final OrderDTO order = createDraftOrder();
        facade.orderAPI().addPancake(order, firstMenuPancake(), 1);

        final ApiResponse<OrderDTO> response = facade.orderAPI().confirm(order);

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertEquals(OrderDTO.StatusDTO.CONFIRMED, response.getBody().status());
    }

    @Test
    @Order(70)
    public void GivenDraftOrder_WhenCancelling_ThenShouldSucceed_Test() {
        final OrderDTO order = createDraftOrder();

        final ApiResponse<?> response = facade.orderAPI().cancel(order);

        Assertions.assertEquals(true, response.isSuccess());
    }

    @Test
    @Order(80)
    public void GivenDraftOrder_WhenRequestingStatus_ThenShouldReturnDraft_Test() {
        final OrderDTO order = createDraftOrder();

        final ApiResponse<OrderDTO.StatusDTO> response = facade.orderAPI().getStatus(order);

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertEquals(OrderDTO.StatusDTO.DRAFT, response.getBody());
    }

    // ---------------------------------------------------------------------
    // ChefAPI
    // ---------------------------------------------------------------------

    @Test
    @Order(90)
    public void GivenConfirmedOrder_WhenChefRequestsNextOrder_ThenShouldReturnOrder_Test() {
        confirmedOrder();

        final ApiResponse<CookOrderDTO> response = facade.chefAPI().nextOrder();

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertNotNull(response.getBody());
    }

    @Test
    @Order(100)
    public void GivenConfirmedOrder_WhenChefStartsCooking_ThenStatusShouldBeCooking_Test() {
        final OrderDTO order = confirmedOrder();

        final ApiResponse<?> response = facade.chefAPI().start(new CookOrderDTO(order.id(), null, null));

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertEquals(OrderDTO.StatusDTO.COOKING, statusOf(order.id()));
    }

    @Test
    @Order(110)
    public void GivenCookingOrder_WhenChefCompletesCooking_ThenStatusShouldBeReady_Test() {
        final OrderDTO order = confirmedOrder();
        facade.chefAPI().start(new CookOrderDTO(order.id(), null, null));

        final ApiResponse<?> response = facade.chefAPI().complete(new CookOrderDTO(order.id(), null, null));

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertEquals(OrderDTO.StatusDTO.READY, statusOf(order.id()));
    }

    // ---------------------------------------------------------------------
    // DeliveryAPI
    // ---------------------------------------------------------------------

    @Test
    @Order(120)
    public void GivenReadyOrder_WhenCourierRequestsNextDelivery_ThenShouldReturnDelivery_Test() {
        readyOrderId();
        final UserDTO courier = registerCourier();

        final ApiResponse<DeliveryDTO> response = facade.deliveryAPI().nextDelivery(courier);

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertNotNull(response.getBody());
    }

    @Test
    @Order(130)
    public void GivenReadyOrder_WhenCourierStartsDelivery_ThenStatusShouldBeDelivering_Test() {
        final Long orderId = readyOrderId();

        final ApiResponse<?> response = facade.deliveryAPI().start(new DeliveryDTO(null, null, orderId));

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertEquals(OrderDTO.StatusDTO.DELIVERING, statusOf(orderId));
    }

    @Test
    @Order(140)
    public void GivenDeliveringOrder_WhenCourierCompletesDelivery_ThenStatusShouldBeCompleted_Test() {
        final Long orderId = readyOrderId();
        facade.deliveryAPI().start(new DeliveryDTO(null, null, orderId));

        final ApiResponse<?> response = facade.deliveryAPI().complete(new DeliveryDTO(null, null, orderId));

        Assertions.assertEquals(true, response.isSuccess());
        Assertions.assertEquals(OrderDTO.StatusDTO.COMPLETED, statusOf(orderId));
    }

    // ---------------------------------------------------------------------
    // Concurrency / race conditions
    // ---------------------------------------------------------------------

    @Test
    @Order(150)
    public void GivenMultipleDisciples_WhenCreatingOrdersConcurrently_ThenAllOrdersShouldHaveUniqueIds_Test() throws InterruptedException {
        final int threadCount = 32;
        final UserDTO[] users = new UserDTO[threadCount];
        for (int i = 0; i < threadCount; i++) {
            users[i] = registerDisciple();
        }

        final Set<Long> orderIds = ConcurrentHashMap.newKeySet();
        final AtomicInteger successCount = new AtomicInteger();
        final ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        final CountDownLatch startGate = new CountDownLatch(1);
        final CountDownLatch doneGate = new CountDownLatch(threadCount);

        try {
            for (int i = 0; i < threadCount; i++) {
                final UserDTO user = users[i];
                executor.submit(() -> {
                    try {
                        startGate.await();
                        final ApiResponse<OrderDTO> response = facade.orderAPI().create(user, new AddressDTO(1, 1));
                        if (response.isSuccess() && response.getBody() != null) {
                            successCount.incrementAndGet();
                            orderIds.add(response.getBody().id());
                        }
                    } catch (final InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        doneGate.countDown();
                    }
                });
            }

            startGate.countDown();
            Assertions.assertTrue(doneGate.await(10, TimeUnit.SECONDS), "Concurrent order creation timed out");
        } finally {
            executor.shutdownNow();
        }

        Assertions.assertEquals(threadCount, successCount.get(), "Every concurrent order creation should succeed");
        Assertions.assertEquals(threadCount, orderIds.size(), "Concurrently created orders must have unique ids");
    }

    @Test
    @Order(160)
    public void GivenConfirmedOrder_WhenMultipleChefsStartCookingConcurrently_ThenOrderShouldRemainConsistent_Test() throws InterruptedException {
        final Long orderId = confirmedOrder().id();

        final int threadCount = 16;
        final AtomicInteger successCount = new AtomicInteger();
        final ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        final CountDownLatch startGate = new CountDownLatch(1);
        final CountDownLatch doneGate = new CountDownLatch(threadCount);

        try {
            for (int i = 0; i < threadCount; i++) {
                executor.submit(() -> {
                    try {
                        startGate.await();
                        final ApiResponse<?> response = facade.chefAPI().start(new CookOrderDTO(orderId, null, null));
                        if (response.isSuccess()) {
                            successCount.incrementAndGet();
                        }
                    } catch (final InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        doneGate.countDown();
                    }
                });
            }

            startGate.countDown();
            Assertions.assertTrue(doneGate.await(10, TimeUnit.SECONDS), "Concurrent start cooking timed out");
        } finally {
            executor.shutdownNow();
        }

        // At least one chef must have been able to start cooking, and the order must not be
        // left in a corrupted state - regardless of how the threads interleaved it ends up COOKING.
        Assertions.assertTrue(successCount.get() >= 1, "At least one chef should start cooking");
        Assertions.assertEquals(OrderDTO.StatusDTO.COOKING, statusOf(orderId), "Order must remain in a consistent COOKING state");
    }

    // ---------------------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------------------

    private UserDTO registerDisciple() {
        return register(RoleDTO.DISCIPLE, "disciple");
    }

    private UserDTO registerCourier() {
        return register(RoleDTO.COURIER, "courier");
    }

    private UserDTO register(final RoleDTO role, final String prefix) {
        final String username = prefix + "_" + usernameSequence.incrementAndGet();
        final String password = "12345678";
        final CreateUserDTO createUserDTO = new CreateUserDTO(prefix, username, password, role);
        Assertions.assertTrue(facade.userAPI().create(createUserDTO).isSuccess());

        final ApiResponse<UserDTO> signInResponse = facade.userAPI().signIn(new SignInDTO(username, password));
        Assertions.assertTrue(signInResponse.isSuccess());
        return signInResponse.getBody();
    }

    private OrderDTO createDraftOrder() {
        final UserDTO user = registerDisciple();
        final ApiResponse<OrderDTO> response = facade.orderAPI().create(user, new AddressDTO(10, 20));
        Assertions.assertTrue(response.isSuccess());
        return response.getBody();
    }

    private OrderDTO confirmedOrder() {
        final OrderDTO order = createDraftOrder();
        facade.orderAPI().addPancake(order, firstMenuPancake(), 1);
        final ApiResponse<OrderDTO> confirm = facade.orderAPI().confirm(order);
        Assertions.assertTrue(confirm.isSuccess());
        return confirm.getBody();
    }

    private Long readyOrderId() {
        final Long orderId = confirmedOrder().id();
        Assertions.assertTrue(facade.chefAPI().start(new CookOrderDTO(orderId, null, null)).isSuccess());
        Assertions.assertTrue(facade.chefAPI().complete(new CookOrderDTO(orderId, null, null)).isSuccess());
        return orderId;
    }

    private PancakeDTO firstMenuPancake() {
        return facade.orderAPI().menu().getBody().pancakes().get(0);
    }

    private PancakeDTO pancakeWith(final Ingredient... presentIngredients) {
        final Map<Ingredient, Integer> ingredients = new HashMap<>();
        for (final Ingredient ingredient : presentIngredients) {
            ingredients.put(ingredient, 1);
        }
        return new PancakeDTO(1L, "Test Pancake", null, ingredients);
    }

    private IngredientDTO ingredientDTO(final Ingredient ingredient) {
        return new IngredientDTO(ingredient.name(), ingredient.getDisplayName());
    }

    private void assertValidationError(final ApiResponse<?> response, final String expectedField) {
        Assertions.assertFalse(response.isSuccess());
        Assertions.assertNotNull(response.getErrorFields());
        Assertions.assertTrue(response.getErrorFields().containsKey(expectedField));
    }

    private OrderDTO.StatusDTO statusOf(final Long orderId) {
        return facade.orderAPI().getStatus(new OrderDTO(orderId, null, null, null)).getBody();
    }
}
