public class GameStateStack {

    private StackNode top;

    public GameStateStack() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(GameState state) {
        StackNode node = new StackNode(state);
        node.next = top;
        top = node;
    }

    public GameState pop() {
        if (isEmpty()) return null;
        GameState state = top.state;
        top = top.next;
        return state;
    }

    public void clear() {
        top = null;
    }
}
