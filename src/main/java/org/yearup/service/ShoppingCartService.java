package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        List<CartItem> cartItems =
                shoppingCartRepository.findByUserId(userId);

        for (CartItem cartItem : cartItems)
        {
            Product product =
                    productService.getById(cartItem.getProductId());

            ShoppingCartItem item = new ShoppingCartItem();

            item.setProduct(product);
            item.setQuantity(cartItem.getQuantity());

            cart.add(item);
        }

        return cart;
    }
    @Transactional
    public ShoppingCart updateProduct(int id, int productId, int quantity)
    {
        if (quantity < 1)
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be at least 1"
            );
        }

        CartItem cartItem =
                shoppingCartRepository.findByUserIdAndProductId(
                        id, productId
                );

        if (cartItem == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found in cart"
            );
        }

        cartItem.setQuantity(quantity);

        shoppingCartRepository.save(cartItem);

        return getByUserId(id);
    }


        @Transactional
        public ShoppingCart clearCart(int id)
        {
            shoppingCartRepository.deleteByUserId(id);

            return getByUserId(id);
        }

    @Transactional
    public ShoppingCart addProduct(int id, int productId)
    {
        Product product = productService.getById(productId);

        if (product == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }

        CartItem cartItem =
                shoppingCartRepository.findByUserIdAndProductId(
                        id, productId
                );

        if (cartItem == null)
        {
            cartItem = new CartItem();

            cartItem.setUserId(id);
            cartItem.setProductId(productId);
            cartItem.setQuantity(1);
        }
        else
        {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        }

        shoppingCartRepository.save(cartItem);

        return getByUserId(id);
    }

    // add additional methods here
}
