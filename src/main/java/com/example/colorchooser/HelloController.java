package com.example.colorchooser;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.StringConverter;

import java.util.function.UnaryOperator;

public class HelloController {
    @FXML private Slider redSlider, greenSlider, blueSlider;
    @FXML private TextField redField, greenField, blueField;
    @FXML private Rectangle colorSwatch;

    // Safe converter: blanks/non-numbers become 0 (prevents NFE at startup)
    private static final StringConverter<Number> INT_CONVERTER = new StringConverter<>() {
        @Override public String toString(Number n) { return (n == null) ? "0" : Integer.toString(n.intValue()); }
        @Override public Number fromString(String s) {
            if (s == null || s.isBlank()) return 0;
            try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
        }
    };

    @FXML private void initialize() {
        // 0–255 sliders
        for (var s : new Slider[]{ redSlider, greenSlider, blueSlider }) {
            s.setMin(0); s.setMax(255); s.setBlockIncrement(1);
        }

        UnaryOperator<TextFormatter.Change> filter = ch -> {
            String t = ch.getControlNewText();
            if (t.isEmpty()) return ch;                 // allow blank, treated as 0 by converter
            if (!t.matches("\\d{1,3}")) return null;    // max 3 digits
            try {
                int v = Integer.parseInt(t);
                return (v >= 0 && v <= 255) ? ch : null;
            } catch (Exception e) {
                return null;
            }
        };
        redField.setTextFormatter(new TextFormatter<>(filter));
        greenField.setTextFormatter(new TextFormatter<>(filter));
        blueField.setTextFormatter(new TextFormatter<>(filter));

        redSlider.setValue(128);   greenSlider.setValue(128);   blueSlider.setValue(128);
        redField.setText("128");   greenField.setText("128");   blueField.setText("128");

        Bindings.bindBidirectional(redField.textProperty(),   redSlider.valueProperty(),   INT_CONVERTER);
        Bindings.bindBidirectional(greenField.textProperty(), greenSlider.valueProperty(), INT_CONVERTER);
        Bindings.bindBidirectional(blueField.textProperty(),  blueSlider.valueProperty(),  INT_CONVERTER);

        var fill = Bindings.createObjectBinding(() ->
                        Color.rgb((int)Math.round(redSlider.getValue()),
                                (int)Math.round(greenSlider.getValue()),
                                (int)Math.round(blueSlider.getValue())),
                redSlider.valueProperty(), greenSlider.valueProperty(), blueSlider.valueProperty());
        colorSwatch.fillProperty().bind(fill);
    }
}
