public class B3_HalfTheRed extends World {
    public int red;
    public int blue;
    public int green;
//    booolean hi;
//    hi = false;
    public int dinosaur;

    public void go() {
        plane.loadBackGround("OIP.jpg");
   //     plane.showBackGround();

        //todo: make the filter cover the whole picture

        //todo: make the picture graysacle

        //todo: make the picutr have a gradient

        //todo: move the filter to be on the main charter ofd adventure time
        for (int y = 1; y < 500; y = y + 1) {
            for (int x = 1; 1000> x ; x = x + 1) {
                plane.teleport(x, y);

                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();
               plane.teleport(x*2, y*2);
                plane.setPixelColor(y/2, red, 0);
                //todo: choose something else to filter using if statemtns
                plane.teleport(x*2+1, y*2+1);
                //todo: change the color of the yellow dog!
//                if( 250 >red && red >192  && green > 150 && blue >240) {
//
//                    plane.setPixelColor(255, 0, 0);
//                } else {
                    plane.setPixelColor(red, 0, x/4);
                plane.teleport(x*2+1, y*2);
                plane.setPixelColor(y/2, red/4, 200);
                plane.teleport(x*2, y*2+1);
                plane.setPixelColor(red, (blue+green)/2, blue);
//                }
            }
        }
        plane.pausetime = 0;
        plane.teleport(500, 400);
       dinosaur = plane.random(0,2);

       // = assingment aka giving a value to a variable ex: int c = 0;
       // == question aka does the values of the varibales match ex: if (x == 2){}
        if(dinosaur == 0)
        {
            plane.house(100);
        }
        else
        {
            plane.circle(100);
        }

    }
}

