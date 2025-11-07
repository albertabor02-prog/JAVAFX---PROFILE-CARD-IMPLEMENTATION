package com.example.albert;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class HelloController {

    @FXML
    private ImageView profileImage;

    @FXML
    private Label nameLabel;

    @FXML
    private Label descLabel;

    @FXML
    private Button followButton;

    private boolean showingFirst = true;

    @FXML
    public void initialize() {
        Image image1 = new Image(getClass().getResourceAsStream("Suzy.JPG"));
        profileImage.setImage(image1);
        nameLabel.setText("Bae Suzy");
    }

    @FXML
    protected void onChangeImageClick() {
        if (showingFirst) {
            Image image2 = new Image(getClass().getResourceAsStream("Bae.JPG"));
            profileImage.setImage(image2);
            nameLabel.setText("Bae Suzy");
        } else {
            Image image1 = new Image(getClass().getResourceAsStream("Suzy.JPG"));
            profileImage.setImage(image1);
            nameLabel.setText("Bae Suzy…");
        }
        showingFirst = !showingFirst;
    }
}
