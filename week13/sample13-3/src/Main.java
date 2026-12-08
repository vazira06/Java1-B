void main() throws IOException {
    int radius;
    double area;

    radius = input.readData("원의 반지름");   //Call by Name

    area = compute.circleArea(radius);   // Call by Value

    output.display("원의 반지름", radius);  // Call by Value
    output.display("원의 면적", area); // Call by Value
}
