package org.example;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class GalleryImageTest {
    private GalleryImage galleryImage;

    @BeforeEach
    void setUp(){
        galleryImage = new GalleryImage("Mountain", "/mountain.jpg", Set.of("mountain"));
    }
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" "})
    void testEmptyNullTitle(String title){
        assertThrows(IllegalArgumentException.class, () -> new GalleryImage(title, "/a.jpg", Set.of("nature")));
    }

    @Test
    void testNullTags(){
        assertThrows(NullPointerException.class, () -> new GalleryImage("a", "/a.jpg", null));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" "})
    void testUpdateWithEmptyTitle(String title){
        assertThrows(IllegalArgumentException.class, () -> galleryImage.updateDetails(title, Set.of("Nature")));
    }

    @Test
    void testUpdateWithNullTags(){
        assertThrows(NullPointerException.class, () -> galleryImage.updateDetails("mountain2", null));
    }

    @Test
    void testAllSame(){
        assertEquals("Mountain", galleryImage.getTitle());
        assertEquals("/mountain.jpg", galleryImage.getImagePath());
        assertEquals(Set.of("mountain"), galleryImage.getTags());
    }
    @Test
    void testDifferentDet(){
        assertNotEquals("Desert", galleryImage.getTitle());
        assertNotEquals("/desert.jpg", galleryImage.getImagePath());
        assertNotEquals(Set.of("desert"), galleryImage.getTitle());
    }

    @Test
    void testNotFormattedTags(){
        Set<String> tags = Set.of("DeSERt");
        GalleryImage _galleryImage = new GalleryImage("Desert", "/desert.jpg", tags);
        assertEquals(Set.of("desert"), _galleryImage.getTags());
    }
}   
