package batailleNavale.models;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Cercle.class, name = "Cercle"),
        @JsonSubTypes.Type(value = Rectangle.class, name = "Rectangle"),
        @JsonSubTypes.Type(value = Croix.class, name = "Croix"),
        @JsonSubTypes.Type(value = Triangle.class, name = "Triangle")
})
public abstract class Forme {
    public abstract double SurfaceForme();
    public abstract double PerimetreForme();
    public abstract void afficher();
}

