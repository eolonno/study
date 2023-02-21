package be.ehb.goodsfinder.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity
public class Goods implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private long Id;
    @ColumnInfo(name = "title")
    private String title;
    @ColumnInfo(name = "place_of_discovery")
    private String placeOfDiscovery;
    @ColumnInfo(name = "description")
    private String description;
    @ColumnInfo(name = "image")
    private String image;

    public Goods() {
    }

    @Ignore
    public Goods(String recipeName, String recipeIngredients, String recipeDescription, String recipeImage) {
        this.title = recipeName;
        this.placeOfDiscovery = recipeIngredients;
        this.description = recipeDescription;
        this.image = recipeImage;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPlaceOfDiscovery() {
        return placeOfDiscovery;
    }

    public void setPlaceOfDiscovery(String placeOfDiscovery) {
        this.placeOfDiscovery = placeOfDiscovery;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}


