package ra.demo.bai1;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {
    private final RedisTemplate<String, Object> redisTemplate;

    public void saveCart(Long userId, Cart cart) {
        redisTemplate.opsForValue()
                .set("cart:" + userId, cart);
    }

    public Cart getCart(Long userId) {
        return (Cart) redisTemplate.opsForValue()
                .get("cart:" + userId);
    }

    public void removeCart(Long userId) {
        redisTemplate.delete("cart:" + userId);
    }
}