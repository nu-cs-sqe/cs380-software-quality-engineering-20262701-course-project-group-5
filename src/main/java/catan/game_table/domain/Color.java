package catan.game_table.domain;

public enum Color {
    NONE {
        public String toString() {
            return "None";
        }
    },
    RED {
        public String toString() {
            return "Red";
        }
    },
    BLUE {
        public String toString() {
            return "Blue";
        }
    },
    WHITE {
        public String toString() {
            return "White";
        }
    },
    ORANGE {
        public String toString() {
            return "Orange";
        }
    }
}
