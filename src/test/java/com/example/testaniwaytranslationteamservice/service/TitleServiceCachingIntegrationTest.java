package com.example.testaniwaytranslationteamservice.service;

import com.example.testaniwaytranslationteamservice.config.CacheConfig;
import com.example.testaniwaytranslationteamservice.dto.title.TitleCardDto;
import com.example.testaniwaytranslationteamservice.repository.ChapterRepository;
import com.example.testaniwaytranslationteamservice.repository.TeamRepository;
import com.example.testaniwaytranslationteamservice.repository.TitleRepository;
import com.redis.testcontainers.RedisContainer;
import jakarta.activation.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest(classes = {
        TitleService.class,
        CacheConfig.class
})
@Testcontainers
@ActiveProfiles("test")
@EnableAutoConfiguration(exclude = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class,
        JpaRepositoriesAutoConfiguration.class
})
public class TitleServiceCachingIntegrationTest {
    public static final int A_PAGE = 0;
    public static final int A_SIZE = 10;

    public static final Long AN_ID = 1L;
    public static final String A_NAME = "Test Title";
    public static final String AN_ORIGINAL_NAME = "オリジナルタイトル";
    public static final Integer A_YEAR = 2023;
    public static final String A_DESCRIPTION = "This is a test title description.";
    public static final String A_BACKGROUND_IMAGE_URL = "https://example.com/background.jpg";

    @Container
    static RedisContainer redisContainer = new RedisContainer("redis:7.4.2");

    @DynamicPropertySource
    static void redisProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.redis.host", redisContainer::getHost);
        registry.add("spring.data.redis.port", () -> redisContainer.getMappedPort(6379));
    }

    @MockitoBean
    DataSource dataSource;

    @MockitoBean
    TitleRepository titleRepository;

    @MockitoBean
    ChapterRepository chapterRepository;

    @MockitoBean
    TeamRepository teamRepository;

    @Autowired
    TitleService titleService;

    @Autowired
    CacheConfig cacheConfig;

    @Test
    void givenRedisCache_whenGetTitles_thenReturnTitlesFromCache() {
        TitleCardDto titleCardDto = TitleCardDto.builder()
                .id(AN_ID)
                .name(A_NAME)
                .originalName(AN_ORIGINAL_NAME)
                .year(A_YEAR)
                .description(A_DESCRIPTION)
                .backgroundImageUrl(A_BACKGROUND_IMAGE_URL)
                .build();

        Pageable pageable = PageRequest.of(A_PAGE, A_SIZE);

        Page<TitleCardDto> page = new PageImpl<>(List.of(titleCardDto));

        given(titleRepository.findAllTitleCards(pageable))
                .willReturn(page);

        List<TitleCardDto> result1 = titleService.getAllTitles(A_PAGE, A_SIZE);
        assertThat(result1).hasSize(1);
        assertThat(result1.getFirst()).isEqualTo(titleCardDto);

        List<TitleCardDto> result2 = titleService.getAllTitles(A_PAGE, A_SIZE);
        assertThat(result2).hasSize(1);
        assertThat(result2.getFirst()).isEqualTo(titleCardDto);

        assertThat(redisContainer.isRunning()).isTrue();

        verify(titleRepository, times(1)).findAllTitleCards(pageable);
    }
}
