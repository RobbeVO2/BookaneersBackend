package be.kdg.bookaneers.domain.enums;

public enum Stage { EMPTY, STEM, LEAVE1, LEAVE2, LEAVE3, LEAVE4, HEAD, CENTER, PETAL1, PETAL2, PETAL3, PETAL4;

    public Stage next() {
        return switch (this) {
            case EMPTY -> STEM;
            case STEM -> LEAVE1;
            case LEAVE1 -> LEAVE2;
            case LEAVE2 -> LEAVE3;
            case LEAVE3 -> LEAVE4;
            case LEAVE4 -> HEAD;
            case HEAD -> CENTER;
            case CENTER -> PETAL1;
            case PETAL1 -> PETAL2;
            case PETAL2 -> PETAL3;
            case PETAL3 -> PETAL4;
            case PETAL4 -> PETAL4;
        };
    }
}
