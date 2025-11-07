package es.fpsumma.dam1.game;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import es.fpsumma.dam1.bot.Bot;

import javax.swing.*;
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "@type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Wall.class,   name = "wall"),
        @JsonSubTypes.Type(value = Bot.class,   name = "bot"),
        @JsonSubTypes.Type(value = Free.class,   name = "free"),

})
public interface BoardItem{
    default boolean isFree(){
        return false;
    }


    char symbol();
}




