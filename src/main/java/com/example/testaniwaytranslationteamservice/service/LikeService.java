package com.example.testaniwaytranslationteamservice.service;

import com.example.testaniwaytranslationteamservice.dto.title.LikeTitleRequest;
import com.example.testaniwaytranslationteamservice.dto.title.UnlikeTitleRequest;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class LikeService {
    UserService userService;
    TitleService titleService;

    @Autowired
    public LikeService(UserService userService, TitleService titleService) {
        this.userService = userService;
        this.titleService = titleService;
    }

    @Transactional
    public void likeTitle(@Valid LikeTitleRequest request) {
        userService.likeTitle(request);
        titleService.likeTitle(request);
    }

    @Transactional
    public void unlikeTitle(@Valid UnlikeTitleRequest request) {
        userService.unlikeTitle(request);
        titleService.unlikeTitle(request);
    }
}
