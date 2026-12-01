/*Structure of a Complex Number
class Complex {
    public int real;
    public int img;
};
*/

class Solution {
    public Complex add(Complex c1, Complex c2) {
        // code here
    Complex c3= new Complex();
    c3.real= c1.real + c2.real;
    c3.img= c1.img+ c2.img;
    
    return c3;
    }
}