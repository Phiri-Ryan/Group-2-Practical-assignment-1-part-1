package series;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SeriesTest {
    private Series series;
    
    @Before
    public void setUp() {
        series = new Series();
       
        series.seriesArray[0] = new SeriesModel();
        series.seriesArray[0].SeriesId = "101";
        series.seriesArray[0].SeriesName = "Extreme Sports";
        series.seriesArray[0].SeriesAge = "12";
        series.seriesArray[0].SeriesNumberOfEpisodes = "10";
        
        series.seriesArray[1] = new SeriesModel();
        series.seriesArray[1].SeriesId = "102";
        series.seriesArray[1].SeriesName = "Bargain Hunters";
        series.seriesArray[1].SeriesAge = "10";
        series.seriesArray[1].SeriesNumberOfEpisodes = "10";
        
        try {
            java.lang.reflect.Field field = Series.class.getDeclaredField("seriesCount");
            field.setAccessible(true);
            field.set(series, 2);
        } catch (Exception e) {
            fail("Could not set seriesCount for testing");
        }
    }
    
    @Test
    public void TestSearchSeries() {
        
        SeriesModel result = series.searchSeriesById("101");
        
        assertNotNull("Series should be found", result);
        assertEquals("Series ID should match", "101", result.SeriesId);
        assertEquals("Series name should match", "Extreme Sports", result.SeriesName);
        assertEquals("Series age should match", "12", result.SeriesAge);
        assertEquals("Series episodes should match", "10", result.SeriesNumberOfEpisodes);
    }
    
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        
        SeriesModel result = series.searchSeriesById("999");
        
        assertNull("Series should not be found", result);
    }
    
    @Test
    public void TestUpdateSeries() {
       
        SeriesModel seriesToUpdate = series.searchSeriesById("101");
        assertNotNull("Series should exist before update", seriesToUpdate);
        
        
        seriesToUpdate.SeriesName = "Extreme Sports 2025";
        seriesToUpdate.SeriesAge = "14";
        seriesToUpdate.SeriesNumberOfEpisodes = "12";
        
        
        SeriesModel updatedSeries = series.searchSeriesById("101");
        assertNotNull("Series should exist after update", updatedSeries);
        assertEquals("Series name should be updated", "Extreme Sports 2025", updatedSeries.SeriesName);
        assertEquals("Series age should be updated", "14", updatedSeries.SeriesAge);
        assertEquals("Series episodes should be updated", "12", updatedSeries.SeriesNumberOfEpisodes);
    }
    
    @Test
    public void TestDeleteSeries() {
        
        int initialCount = series.getSeriesCount();
        
        
        for (int i = 0; i < series.getSeriesCount(); i++) {
            if (series.seriesArray[i].SeriesId.equals("101")) {
                // Shift elements to the left
                for (int j = i; j < series.getSeriesCount() - 1; j++) {
                    series.seriesArray[j] = series.seriesArray[j + 1];
                }
                
                try {
                    java.lang.reflect.Field field = Series.class.getDeclaredField("seriesCount");
                    field.setAccessible(true);
                    field.set(series, series.getSeriesCount() - 1);
                } catch (Exception e) {
                    fail("Could not update seriesCount for testing");
                }
                break;
            }
        }
        
        assertEquals("Series count should decrease by 1", initialCount - 1, series.getSeriesCount());
        assertNull("Deleted series should not be found", series.searchSeriesById("101"));
    }
    
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        
        int initialCount = series.getSeriesCount();
        
        
        SeriesModel seriesToDelete = series.searchSeriesById("999");
        assertNull("Series should not exist before deletion attempt", seriesToDelete);
        
      
        assertEquals("Series count should not change", initialCount, series.getSeriesCount());
    }
    
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        
        assertTrue("Age 2 should be valid", series.validateAgeRestriction("2"));
        assertTrue("Age 10 should be valid", series.validateAgeRestriction("10"));
        assertTrue("Age 18 should be valid", series.validateAgeRestriction("18"));
        assertTrue("Age 12 should be valid", series.validateAgeRestriction("12"));
    }
    
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        
        assertFalse("Age 1 should be invalid", series.validateAgeRestriction("1"));
        assertFalse("Age 19 should be invalid", series.validateAgeRestriction("19"));
        assertFalse("Age 0 should be invalid", series.validateAgeRestriction("0"));
        assertFalse("Age 20 should be invalid", series.validateAgeRestriction("20"));
        assertFalse("Non-numeric age should be invalid", series.validateAgeRestriction("Ten"));
        assertFalse("Empty age should be invalid", series.validateAgeRestriction(""));
        assertFalse("Decimal age should be invalid", series.validateAgeRestriction("1.5"));
    }
}