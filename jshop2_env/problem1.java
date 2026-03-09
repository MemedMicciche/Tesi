import java.util.LinkedList;
import JSHOP2.*;

public class problem1
{
	private static String[] defineConstants()
	{
		String[] problemConstants = new String[5];

		problemConstants[0] = "alpha";
		problemConstants[1] = "drone";
		problemConstants[2] = "kit_emergenza_1";
		problemConstants[3] = "kit_emergenza_2";
		problemConstants[4] = "false";

		return problemConstants;
	}

	private static void createState0(State s)	{
		s.add(new Predicate(5, 0, new TermList(TermConstant.getConstant(6), TermList.NIL)));
		s.add(new Predicate(0, 0, new TermList(TermConstant.getConstant(6), new TermList(new TermNumber(10.0), new TermList(new TermNumber(0.0), TermList.NIL)))));
		s.add(new Predicate(2, 0, new TermList(TermConstant.getConstant(6), new TermList(new TermNumber(0.0), TermList.NIL))));
		s.add(new Predicate(5, 0, new TermList(TermConstant.getConstant(7), TermList.NIL)));
		s.add(new Predicate(0, 0, new TermList(TermConstant.getConstant(7), new TermList(new TermNumber(0.0), new TermList(new TermNumber(0.0), TermList.NIL)))));
		s.add(new Predicate(2, 0, new TermList(TermConstant.getConstant(7), new TermList(new TermNumber(0.0), TermList.NIL))));
		s.add(new Predicate(1, 0, new TermList(TermConstant.getConstant(8), new TermList(new TermNumber(10.0), new TermList(new TermNumber(10.0), TermList.NIL)))));
		s.add(new Predicate(1, 0, new TermList(TermConstant.getConstant(9), new TermList(new TermNumber(20.0), new TermList(new TermNumber(20.0), TermList.NIL)))));
	}

	public static LinkedList<Plan> getPlans()
	{
		LinkedList<Plan> returnedPlans = new LinkedList<Plan>();
		TermConstant.initialize(11);

		Domain d = new drone_domain();

		d.setProblemConstants(defineConstants());

		State s = new State(6, d.getAxioms());

		JSHOP2.initialize(d, s);

		TaskList tl;
		SolverThread thread;

		createState0(s);

		tl = new TaskList(2, false);
		tl.subtasks[0] = new TaskList(new TaskAtom(new Predicate(0, 0, new TermList(TermConstant.getConstant(8), new TermList(new TermNumber(40.0), new TermList(new TermNumber(10.0), new TermList(TermConstant.getConstant(10), TermList.NIL))))), true, false));
		tl.subtasks[1] = new TaskList(new TaskAtom(new Predicate(0, 0, new TermList(TermConstant.getConstant(9), new TermList(new TermNumber(30.0), new TermList(new TermNumber(30.0), new TermList(TermConstant.getConstant(10), TermList.NIL))))), true, false));

		thread = new SolverThread(tl, 1);
		thread.start();

		try {
			while (thread.isAlive())
				Thread.sleep(500);
		} catch (InterruptedException e) {
		}

		returnedPlans.addAll( thread.getPlans() );

		return returnedPlans;
	}

	public static LinkedList<Predicate> getFirstPlanOps() {
		return getPlans().getFirst().getOps();
	}
}