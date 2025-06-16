 package robotsim;

 public class Edge {
	    private Component source;
	    private Component target;
	    private double weight;

	    public Edge(Component source, Component target, double weight) {
	        this.source = source;
	        this.target = target;
	        this.weight = weight;
	    }

	    public Component getSource() { return source; }
	    public Component getTarget() { return target; }
	    public double getWeight() { return weight; }
	}