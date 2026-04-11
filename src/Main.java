import java.util.*;

class Main {
    //task 1
    public static String assignment1(ArrayList<ArrayList<Integer>> list, int x, int y) {
        if (x <= 0 || x > list.size()) {
            return "ERROR!";
        }
        ArrayList<Integer> row = list.get(x - 1);
        if (y <= 0 || y > row.size()) {
            return "ERROR!";
        }
        return String.valueOf(row.get(y - 1));
    }


    //task 2
    public static void assignment_2(ArrayList<Integer> list, Scanner sc) {
        String action = sc.next();
        if (action.equals("Insert")) {
            int index = sc.nextInt();
            int value = sc.nextInt();
            list.add(index, value);
        } else if (action.equals("Delete")) {
            int index = sc.nextInt();
            list.remove(index);
        }
    }


    //task 3
    public static void task_3(int command, LinkedList<Integer> shelf, Scanner sc) {
        if (command == 1) {
            shelf.addFirst(sc.nextInt());
        } else if (command == 2) {
            shelf.addLast(sc.nextInt());
        } else if (command == 3) {
            System.out.print(shelf.removeFirst() + " ");
        } else if (command == 4) {
            System.out.print(shelf.removeLast() + " ");
        }

    }


    //task 4
    public static void task_4(Stack<Integer> stack) {
        if (stack.isEmpty()) return;

        int top = stack.pop();
        task_4(stack);
        insertAtBottom(stack, top);
    }

    public static void insertAtBottom(Stack<Integer> stack, int element) {
        if (stack.isEmpty()) {
            stack.push(element);
            return;
        }

        int top = stack.pop();
        insertAtBottom(stack, element);
        stack.push(top);
    }


    //task 5
    public static int countStudents(int[] students, int[] samsas) {
        Queue<Integer> q = new LinkedList<>();
        for (int s : students) {
            q.add(s);
        }

        int i = 0;
        int attempts = 0;

        while (!q.isEmpty() && attempts < q.size()) {
            if (q.peek() == samsas[i]) {
                q.poll();
                i++;
                attempts = 0;
            } else {
                q.add(q.poll());
                attempts++;
            }
        }

        return q.size();
    }



    //task 6
    //
    public static void heapify(int[] arr, int n, int i) {
        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }

        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }

        if (smallest != i) {
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;

            heapify(arr, n, smallest);
        }

    }
    public static void buildHeap(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }






    public static void main(String[] args) {

        //assignment 1
        /*
        Scanner input = new Scanner(System.in);
        if (!input.hasNextInt()) return;
        int n = input.nextInt();
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int d = input.nextInt();
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                row.add(input.nextInt());
            }
            list.add(row);
        }

        if (!input.hasNextInt())
            return;
        int queries = input.nextInt();
        for (int j = 0; j < queries; j++) {
            int x = input.nextInt();
            int y = input.nextInt();
            System.out.println(assignment1(list, x, y));
        }

        input.close();



        //task 2
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            assignment_2(list, sc);
        }
        for (int num : list) {
            System.out.print(num + " ");
        }



        //task 3
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        LinkedList<Integer> shelf = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            int command = sc.nextInt();
            task_3(command,shelf,sc);
        }




        //task 4
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            stack.push(sc.nextInt());
        }
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        sc.close();



        //task 5
        int[] students = {1, 1, 1, 0, 0, 1};
        int[] samsas = {1, 0, 0, 0, 1, 1};
        System.out.println(countStudents(students, samsas));
*/
        //task 6
        int[] arr = {12, 11, 13, 5, 6, 7};
        buildHeap(arr);
        System.out.println(Arrays.toString(arr));



    }
}