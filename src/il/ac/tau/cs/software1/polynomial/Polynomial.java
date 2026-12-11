	package il.ac.tau.cs.software1.polynomial;

	/*
	* A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
	*/
	public class Polynomial {

		private double [] coefficients;

		/*
		* Creates the zero polynomial: p(x) = 0 for every x.
		*/
		public Polynomial() {
			coefficients = new double[]{0};
		}

		/*
		* Creates a new polynomial with the given coefficients:
		* coefficients[i] is the coefficient of x^i.
		*
		* @pre: coefficients != null && coefficients.length >= 1
		* @post: later changes to the given array do not change this polynomial
		*/
		public Polynomial(double[] coefficients) {
			this.coefficients = coefficients.clone();
		}

		/*
		* Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
		* The degree of the zero polynomial is 0.
		*/
		public int getDegree() {
			for(int i = coefficients.length-1;i>0;i--)
			{
				if (coefficients[i]!= 0){
					return i;
				}
			}
			return 0;
		}

		/*
		* Returns the coefficient of x^n in this polynomial
		* (which is 0 if n is larger than the degree).
		*
		* @pre: n >= 0
		*/
		public double getCoefficient(int n) {
			if (n >= this.coefficients.length) {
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
			if (n >= coefficients.length)
			{
				double [] pol = new double[n+1];
				for ( int i=0; i<coefficients.length;i++){
					pol[i] = coefficients[i];
				}
				for (int j = coefficients.length;j<n;j++)
					pol[j]=0;
				pol[n] = c;
				coefficients= pol;
			}
			else{
				coefficients[n] = c;
			}
		}

		/*
		* Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
		*
		* @post: this polynomial and the given polynomial are not changed
		*/
		public Polynomial adds(Polynomial polynomial) {
			int given = polynomial.getDegree();
			int min = Math.min(given, this.getDegree());
			int max = Math.max(given, this.getDegree());
			double[] sum = new double[max+1];
			for (int i =0; i<= min;i++)
			{
				sum[i] = polynomial.getCoefficient(i)+ this.coefficients[i];
			}
			if (this.getDegree()>given)
			{
				for(int i = min+1;i<=this.getDegree();i++){
					sum[i] = this.coefficients[i];
				}

			}
			else{
				for(int i = min+1;i<=given;i++){
					sum[i] = polynomial.getCoefficient(i);
				}
			}
			Polynomial s = new Polynomial(sum);
			return s;
		}

		/*
		* Multiplies this polynomial by the number a, and returns the result as a new polynomial.
		*
		* @post: this polynomial is not changed
		*/
		public Polynomial multiply(double a) {
			Polynomial mult;
			double [] newOne = new double[this.getDegree()+1];
			for (int i =0; i<=this.getDegree();i++)
			{
				newOne[i] = a*this.getCoefficient(i);
			}
			mult = new Polynomial(newOne);
			return mult;
		}

		/*
		* Returns the value of this polynomial for the given x.
		*/
		public double computePolynomial(double x) {
			double sum = 0;
			for(int i=0;i<= this.getDegree();i++)
			{
				sum += this.getCoefficient(i)*Math.pow(x, i);
			}
			return sum;
		}

		/*
		* Returns the first derivative of this polynomial, as a new polynomial.
		* The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
		* is a1 + 2*a2*x + ... + n*an*x^(n-1).
		*
		* @post: this polynomial is not changed
		*/
		public Polynomial getFirstDerivation() {
			if(this.getDegree()==0)
				return new Polynomial();
			double [] derivative = new double[this.getDegree()];
			for(int i =0; i< this.getDegree();i++){
				derivative[i] = (i+1)*this.getCoefficient(i+1);
			}
			Polynomial derPolynomial = new Polynomial(derivative);
			return derPolynomial;
		}

		/*
		* Returns true if and only if x is an extremum point (a local minimum or a local maximum)
		* of this polynomial, according to this test: the value of the first derivative at x
		* is 0, and the value of the second derivative at x is not 0.
		*/
		public boolean isExtrema(double x) {
			Polynomial derPolynomial1 = new Polynomial(this.getFirstDerivation().coefficients);
			Polynomial dePolynomial2 = new Polynomial(derPolynomial1.getFirstDerivation().coefficients);
			if(derPolynomial1.computePolynomial(x) == 0 && dePolynomial2.computePolynomial(x) != 0)
				return true;
			return false;
		}
	}
