package org.skypro.skyshop.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void searchWhenStorageIsEmpty() {
        when(storageService.getAllSearchables()).thenReturn(Collections.emptyList());
        Collection<SearchResult> results = searchService.search("test");
        assertThat(results).isEmpty();
    }

    @Test
    void searchWhenPatternIsNullOrBlank() {
        assertTrue(searchService.search(null).isEmpty());
        assertTrue(searchService.search("").isEmpty());
        assertTrue(searchService.search("   ").isEmpty());
    }

    @Test
    void searchWhenObjectsExistButNoMatch() {
        Searchable searchable = createMockSearchable("Bobble", "PRODUCT", UUID.randomUUID());
        when(storageService.getAllSearchables()).thenReturn(List.of(searchable));
        Collection<SearchResult> results = searchService.search("Wobble");
        assertThat(results).isEmpty();
    }

    @Test
    void search_WhenMatchingObjectExists_ThenReturnsCorrectResult() {

        UUID id = UUID.randomUUID();
        Searchable matchingSearchable = createMockSearchable("TestProduct", "PRODUCT", id);
        Searchable nonMatchingSearchable = createMockSearchable("MGS", "ARTICLE", UUID.randomUUID());
        when(storageService.getAllSearchables()).thenReturn(List.of(matchingSearchable, nonMatchingSearchable));
        Collection<SearchResult> results = searchService.search("Test");
        assertThat(results).hasSize(1);
        SearchResult result = results.iterator().next();
        assertEquals(id.toString(), result.getId());
        assertEquals("TestProduct", result.getName());
        assertEquals("PRODUCT", result.getContentType());
    }

    private Searchable createMockSearchable(String term, String contentType, UUID id) {
        Searchable searchable = mock(Searchable.class);
        lenient().when(searchable.getSearchTerm()).thenReturn(term);
        lenient().when(searchable.getContentType()).thenReturn(contentType);
        lenient().when(searchable.getName()).thenReturn(term);
        lenient().when(searchable.getId()).thenReturn(id);
        return searchable;
    }
}