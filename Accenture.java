package employeeApp;

import java.util.Arrays;

public class Accenture {
	public static void main(String args[]) {
		boolean maze[][] = { { true, true, true }, { true, true, true }, { true, true, true } };
		int path[][] = new int[maze.length][maze[0].length];
		pathRet("", maze, 0, 0, path, 1);

	}

	static void pathRet(String p, boolean[][] maze, int r, int c, int path[][], int step) {

		if (r == maze.length - 1 && c == maze[0].length - 1) {
			path[r][c] = step;
			System.out.println("Path:" + p);
			for (int[] arr : path) {

				System.out.println(Arrays.toString(arr));

			}
			System.out.println();
			path[r][c] = 0;
			return;

		}

		if (!maze[r][c]) {
			return;
		}
		maze[r][c] = false;
		path[r][c] = step;
		if (r < maze.length - 1) {
			pathRet(p + "D", maze, r + 1, c, path, step + 1);

		}
		if (c < maze[0].length - 1) {
			pathRet(p + "R", maze, r, c + 1, path, step + 1);

		}
		if (r > 0) {
			pathRet(p + "u", maze, r - 1, c, path, step + 1);
		}
		if (c > 0) {
			pathRet(p + "H", maze, r, c - 1, path, step + 1);
		}
		maze[r][c] = true;
		path[r][c] = 0;
	}

}