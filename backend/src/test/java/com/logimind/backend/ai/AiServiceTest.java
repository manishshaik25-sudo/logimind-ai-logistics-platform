package com.logimind.backend.ai;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AiServiceTest {
 @Test void validAdvice(){assertEquals("HIGH",AiService.validate(new AiService.Advice("DELAY","HIGH","Contact carrier")).priority());}
 @Test void invalidPriority(){assertThrows(IllegalArgumentException.class,()->AiService.validate(new AiService.Advice("DELAY","URGENT","Contact carrier")));}
 @Test void emptyAdvice(){assertThrows(IllegalArgumentException.class,()->AiService.validate(new AiService.Advice("DELAY","HIGH","")));}
}
