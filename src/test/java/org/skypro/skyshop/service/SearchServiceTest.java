package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void search_whenStorageEmpty_returnsEmpty() {
        when(storageService.getAllSearchables()).thenReturn(Collections.emptyList());

        Collection<SearchResult> results = searchService.search("Test");

        assertThat(results).isEmpty();
    }

    @Test
    void search_whenStorageHasItemsButNoMatch_returnsEmpty() {
        Searchable item = mockSearchable("OtherName", "OtherName");
        when(storageService.getAllSearchables()).thenReturn(List.of(item));

        Collection<SearchResult> results = searchService.search("Test");

        assertThat(results).isEmpty();
    }

    @Test
    void search_whenStorageHasMatchingItem_returnsOne() {
        Searchable item = mockSearchable("TestProduct", "TestProduct");
        when(storageService.getAllSearchables()).thenReturn(List.of(item));

        Collection<SearchResult> results = searchService.search("Test");

        assertThat(results).hasSize(1);
    }

    private Searchable mockSearchable(String name, String searchTerm) {
        return new Searchable() {
            @Override
            public String getSearchTerm() {
                return searchTerm;
            }

            @Override
            public String getContentType() {
                return "PRODUCT";
            }

            @Override
            public String getName() {
                return name;
            }

            @Override
            public UUID getId() {
                return UUID.randomUUID();
            }
        };
    }
}