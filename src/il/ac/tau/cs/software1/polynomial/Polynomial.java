package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;
	

	

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		
		this.coefficients = new double[1];
		this.coefficients[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		
		int degree = coefficients.length - 1;
        while (degree > 0 && coefficients[degree] == 0.0) {
            degree--;
	    }
        this.coefficients = new double[degree + 1];
        for (int i = 0; i <= degree; i++) {
            this.coefficients[i] = coefficients[i];
        }
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
	
		return this.coefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		
		if (n < 0 || n >= this.coefficients.length) {
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length) {
			if (c == 0.0) {
				return; // No need to change anything if the new coefficient is 0
			}
			double[] newCoefficients = new double[n + 1];
			for (int i = 0; i < this.coefficients.length; i++) {
				newCoefficients[i] = this.coefficients[i];
			}
			newCoefficients[n] = c;
			this.coefficients = newCoefficients;

		}
		else {
			this.coefficients[n] = c;
			if (n == this.coefficients.length - 1 && c == 0.0){
				this.coefficients = new Polynomial(this.coefficients).coefficients; // Remove trailing zeros
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] newCoefficients = new double[maxDegree + 1];

		for (int i = 0; i <= maxDegree; i++) {
			double coeff1 = this.getCoefficient(i);
			double coeff2 = polynomial.getCoefficient(i);
			newCoefficients[i] = coeff1 + coeff2;
		}

		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0) {
			return new Polynomial(); // Return the zero polynomial
		}
		int degree = this.getDegree();
		double[] newCoefficients = new double[degree + 1];

		for (int i = 0; i <= degree; i++) {
			newCoefficients[i] = this.getCoefficient(i) * a;
		}

		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		int degree = this.getDegree();
		double result = 0.0;
		for (int i = 0; i <= degree; i++) {
			result += this.getCoefficient(i) * Math.pow(x, i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		
		if (this.getDegree() == 0) {
			return new Polynomial(); // The derivative of a constant is the zero polynomial
		}
		double[] newCoefficients = new double[this.getDegree()];
		for (int i = 1; i <= this.getDegree(); i++) {
			newCoefficients[i - 1] = i * this.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();
		return firstDerivative.computePolynomial(x) == 0.0 && secondDerivative.computePolynomial(x) != 0.0;
		
	}
}
