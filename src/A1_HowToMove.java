public class A1_HowToMove extends World {

    int width;

    //todo make a variable that is an int called redColor.
    //give redColor a random value between 0-255
    //use the redColor to change the color of your square
    int redColor;
    //int size;


    public void go() {
        redColor = plane.random(0, 255);
        width = plane.random(1, 10);
        System.out.println("This message will be printed to the window below.");
        plane.pausetime = 2;
        plane.trailWidth = width;
        plane.isTrail = true;
      //  size = 100;
     sqr(100);
    // size = 55;
     sqr(55);
     width = 10;
     plane.trailWidth = width;


triangle(100);
        sqr(200);
        triangle(200);
    }

    //todo: add a paramater called size to triagle that controls how big
    // the triangle.
    public void triangle(int size){
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);

    }

    //this is a method to make a square
    public void sqr(int size){
        plane.setColor(redColor, 0, 155);
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(90);
        plane.move(size);

    }


}

