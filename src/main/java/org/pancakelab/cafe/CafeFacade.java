package org.pancakelab.cafe;

import org.pancakelab.cafe.api.ChefAPI;
import org.pancakelab.cafe.api.DeliveryAPI;
import org.pancakelab.cafe.api.OrderAPI;
import org.pancakelab.cafe.api.UserAPI;
import org.pancakelab.cafe.api.dto.CreateUserDTO;
import org.pancakelab.cafe.api.dto.AddressDTO;
import org.pancakelab.cafe.api.dto.CookOrderDTO;
import org.pancakelab.cafe.api.dto.DeliveryDTO;
import org.pancakelab.cafe.api.dto.IngredientDTO;
import org.pancakelab.cafe.api.dto.MenuDTO;
import org.pancakelab.cafe.api.dto.OrderDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.api.dto.UserDTO;
import org.pancakelab.cafe.controller.ChefController;
import org.pancakelab.cafe.controller.DeliveryController;
import org.pancakelab.cafe.controller.OrderController;
import org.pancakelab.cafe.controller.UserController;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.converter.chef.CookOrderDTOToOrder;
import org.pancakelab.cafe.converter.chef.OrderToCookOrderDTO;
import org.pancakelab.cafe.converter.delivery.DeliveryDTOToOrder;
import org.pancakelab.cafe.converter.delivery.OrderToDeliveryDTO;
import org.pancakelab.cafe.converter.order.AddressDtoToAddress;
import org.pancakelab.cafe.converter.order.AddressToAddressDto;
import org.pancakelab.cafe.converter.user.CreateUserDtoToUser;
import org.pancakelab.cafe.converter.order.IngredientDtoToIngredient;
import org.pancakelab.cafe.converter.order.IngredientToIngredientDto;
import org.pancakelab.cafe.converter.order.MenuToMenuDto;
import org.pancakelab.cafe.converter.order.OrderDtoToOrder;
import org.pancakelab.cafe.converter.order.OrderToOrderDto;
import org.pancakelab.cafe.converter.order.PancakeDtoToPancake;
import org.pancakelab.cafe.converter.order.PancakeToPancakeDto;
import org.pancakelab.cafe.converter.user.UserToUserDto;
import org.pancakelab.cafe.dao.MenuDAO;
import org.pancakelab.cafe.dao.OrderDAO;
import org.pancakelab.cafe.dao.PancakeDAO;
import org.pancakelab.cafe.dao.UserDAO;
import org.pancakelab.cafe.dao.AddressDAO;
import org.pancakelab.cafe.dao.impl.MenuDAOImpl;
import org.pancakelab.cafe.dao.impl.OrderDAOImpl;
import org.pancakelab.cafe.dao.impl.PancakeDAOImpl;
import org.pancakelab.cafe.dao.impl.UserDAOImpl;
import org.pancakelab.cafe.dao.impl.AddressDAOImpl;
import org.pancakelab.cafe.domain.order.Address;
import org.pancakelab.cafe.domain.order.Ingredient;
import org.pancakelab.cafe.domain.order.Menu;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Pancake;
import org.pancakelab.cafe.domain.user.User;
import org.pancakelab.cafe.service.AddressService;
import org.pancakelab.cafe.service.OrderService;
import org.pancakelab.cafe.service.UserService;
import org.pancakelab.cafe.service.impl.AddressServiceImpl;
import org.pancakelab.cafe.service.impl.OrderServiceImpl;
import org.pancakelab.cafe.service.impl.UserServiceImpl;

/**
 * Facade class that builds objects with all dependencies
 */
public class CafeFacade {

    private final UserAPI userAPI;
    private final ChefAPI chefAPI;
    private final DeliveryAPI deliveryAPI;
    private final OrderAPI orderAPI;

    public CafeFacade() {
        final UserDAO userDAO = new UserDAOImpl();
        final OrderDAO orderDAO = new OrderDAOImpl();
        final PancakeDAO pancakeDAO = new PancakeDAOImpl();
        final MenuDAO menuDAO = new MenuDAOImpl(pancakeDAO);
        final AddressDAO addressDAO = new AddressDAOImpl();

        final Converter<CreateUserDTO, User> createUserDtoToUser = new CreateUserDtoToUser();
        final Converter<User, UserDTO> userToUserDto = new UserToUserDto();
        final Converter<Ingredient, IngredientDTO> ingredientToIngredientDto = new IngredientToIngredientDto();
        final Converter<Pancake, PancakeDTO> pancakeToPancakeDto = new PancakeToPancakeDto();
        final Converter<Menu, MenuDTO> menuToMenuDto = new MenuToMenuDto(pancakeToPancakeDto, ingredientToIngredientDto);
        final Converter<AddressDTO, Address> addressDtoToAddress = new AddressDtoToAddress();
        final Converter<Address, AddressDTO> addressToAddressDto = new AddressToAddressDto();
        final Converter<Order, OrderDTO> orderToOrderDto = new OrderToOrderDto(addressToAddressDto, pancakeToPancakeDto);
        final Converter<PancakeDTO, Pancake> pancakeDtoToPancake = new PancakeDtoToPancake();
        final Converter<OrderDTO, Order> orderDtoToOrder = new OrderDtoToOrder(addressDtoToAddress, pancakeDtoToPancake);
        final Converter<IngredientDTO, Ingredient> ingredientDtoToIngredient = new IngredientDtoToIngredient();
        final Converter<Order, CookOrderDTO> orderToCookOrderDto = new OrderToCookOrderDTO(pancakeToPancakeDto);
        final Converter<CookOrderDTO, Order> cookOrderDtoToOrder = new CookOrderDTOToOrder(pancakeDtoToPancake);
        final Converter<Order, DeliveryDTO> orderToDeliveryDto = new OrderToDeliveryDTO(addressToAddressDto);
        final Converter<DeliveryDTO, Order> deliveryDtoToOrder = new DeliveryDTOToOrder(addressDtoToAddress);

        final UserService userService = new UserServiceImpl(userDAO);
        final AddressService addressService = new AddressServiceImpl(addressDAO);
        final OrderService orderService = new OrderServiceImpl(orderDAO, menuDAO, userService, addressService);

        this.userAPI = new UserController(userService, createUserDtoToUser, userToUserDto);
        this.orderAPI = new OrderController(orderService, menuToMenuDto, addressDtoToAddress, orderToOrderDto, orderDtoToOrder, pancakeDtoToPancake, pancakeToPancakeDto, ingredientDtoToIngredient);
        this.chefAPI = new ChefController(orderService, orderToCookOrderDto, cookOrderDtoToOrder);
        this.deliveryAPI = new DeliveryController(orderService, orderToDeliveryDto, deliveryDtoToOrder);
    }

    public UserAPI userAPI() {
        return userAPI;
    }

    public ChefAPI chefAPI() {
        return chefAPI;
    }

    public DeliveryAPI deliveryAPI() {
        return deliveryAPI;
    }

    public OrderAPI orderAPI() {
        return orderAPI;
    }
}

