package com.chauhan.blog.common.api;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PageMeta {

    private int page;

    private int size;

    private long totalElements;

    private int totalPages;

}
