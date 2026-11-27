//December-ราศีธนู
public class Main {
    public static void main(String[] args) {
        Turtle somchai = new Turtle();
        double tiltAngle = 45.0;

        //คันธนู
        int totalLimbs = 2;       // ปีกธนู
        int totalSegments = 15;   // จำนวนข้อต่อความโค้งต่อข้าง
        int thicknessLayers = 10;  // ความหนาของคันธนู

        for (int limb = 0; limb < totalLimbs; limb++) {
            for (int layer = 0; layer < thicknessLayers; layer++) {
                double layerOffset = (layer - (thicknessLayers / 2.0)) * 1.5;


                somchai.up();
                somchai.home();
                somchai.left(tiltAngle + 90);
                somchai.forward(layerOffset);
                somchai.right(90);


                if (limb == 0) {
                    somchai.left(90);
                } else {
                    somchai.right(90);
                }


                if (layer == 0 || layer == thicknessLayers - 1) {
                    somchai.penColor("maroon");
                } else if (layer == 1 || layer == thicknessLayers - 2) {
                    somchai.penColor("darkred");
                } else {
                    somchai.penColor("darkorange");
                }

                somchai.down();


                for (int step = 0; step < totalSegments; step++) {
                    int length = 11;
                    double curveAngle;

                    if (step < 3) {
                        curveAngle = -8.0;
                    } else if (step < 8) {
                        curveAngle = 10.0;
                    } else if (step < 11) {
                        curveAngle = -9.0;
                    } else {
                        length = 7;
                        curveAngle = -38.0;
                    }

                    somchai.forward(length);

                    if (limb == 0) {
                        somchai.left(curveAngle);
                    } else {
                        somchai.right(curveAngle);
                    }
                }
            }
        }

        //สายธนู
        int stringHalves = 2;
        int stringLength = 165;

        for (int half = 0; half < stringHalves; half++) {
            somchai.up();
            somchai.home();
            somchai.left(225);
            somchai.forward(116);
            somchai.right(225);

            somchai.penColor("gold");
            somchai.down();

            if (half == 0) {
                somchai.left(90);
            }
            somchai.forward(stringLength);
        }

        //ก้านลูกธนู
        int shaftLayers = 3;
        int arrowShaftLength = 230;

        for (int layer = 0; layer < shaftLayers; layer++) {
            double shaftOffset = (layer - 1) * 1.2;

            somchai.up();
            somchai.home();
            somchai.left(tiltAngle + 90);
            somchai.forward(shaftOffset);
            somchai.right(90);


            somchai.left(180);
            somchai.forward(116);
            somchai.left(180);

            if (layer == 1) {
                somchai.penColor("red");
            } else {
                somchai.penColor("darkred");
            }

            somchai.down();
            somchai.forward(arrowShaftLength);
        }

        // หัวลูกธนู
        int headLayers = 15;
        for (int layer = 0; layer < headLayers; layer++) {
            double scale = 1.0 - (layer * 0.060);

            somchai.up();
            somchai.home();
            somchai.left(tiltAngle);
            somchai.forward(120 - (layer * 1.40));

            if (layer < 2) {
                somchai.penColor("maroon");
            } else if (layer < 5) {
                somchai.penColor("darkred");
            } else {
                somchai.penColor("orangered");
            }

            somchai.down();
            double[] headAngles = {160, 110, 110};
            double[] headLengths = {36 * scale, 25 * scale, 36 * scale};

            for (int side = 0; side < 3; side++) {
                somchai.left(headAngles[side]);
                somchai.forward(headLengths[side]);
            }
        }


        // หางขนนก
        int featherPairs = 3;
        for (int pair = 0; pair < featherPairs; pair++) {
            for (int thick = 0; thick < 2; thick++) {
                somchai.up();
                somchai.home();
                somchai.left(tiltAngle);
                somchai.left(180);
                somchai.forward(116 - (pair * 11) - (thick * 1.5));
                somchai.left(180);

                somchai.penColor("darkred");
                somchai.down();


                somchai.left(140);
                somchai.forward(24);
                somchai.left(180);
                somchai.forward(24);
                somchai.left(40);


                somchai.right(140);
                somchai.forward(24);
                somchai.right(180);
                somchai.forward(24);
                somchai.right(40);
            }
        }
    }
}
