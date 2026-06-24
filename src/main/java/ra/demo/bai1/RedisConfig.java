package ra.demo.bai1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedisConfig {
    @Bean
    public RedisTemplate<String, Object> redisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, Object> template =
                new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        GenericJackson2JsonRedisSerializer serializer =
                new GenericJackson2JsonRedisSerializer();

        template.setKeySerializer(
                new StringRedisSerializer());

        template.setValueSerializer(serializer);

        template.setHashKeySerializer(
                new StringRedisSerializer());

        template.setHashValueSerializer(serializer);
        template.afterPropertiesSet();
        return template;
    }
}