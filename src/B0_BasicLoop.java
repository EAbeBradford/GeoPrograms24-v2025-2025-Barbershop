public class B0_BasicLoop extends World {
int green;
int blue;
int red;
boolean dog;
    public void go() {
        plane.isTrail=true;
        plane.trailWidth=2;
        plane.pausetime = 1;

        //todo: make 3 rows of squares

        for(int y = 0; y < 3; y++) {
            for (int x = 0; x < 5; x = x + 1) {
                System.out.println("x: " + x);
                plane.teleport(300 + 100* x, y*130);
//plane.startingAngle(0);
                red = 0;
                dog = true;
                blue = 255 - x * 50;
                green = x * 60;
                plane.setColor(red, green, blue);
                plane.square(100);
//                100plane.turn(90);
//                plane.isTrail = false;
//                plane.move(150);
//                plane.turn(270);


            }
        }

    }
}
