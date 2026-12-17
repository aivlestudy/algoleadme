class Solution
{
	public int[] solution(String[] park, String[] routes)
	{
		int[]	dy = {-1, 1, 0, 0};
		int[]	dx = {0, 0, -1, 1};
		int		h = park.length;
		int		w = park[0].length();
		int		y = 0;
		int		x = 0;

		for (int i = 0; i < h; i++)
		{
			for (int j = 0; j < w; j++)
			{
				if (park[i].charAt(j) == 'S')
				{
					y = i;
					x = j;
				}
			}
		}

		for (int r = 0; r < routes.length; r++)
		{
			int		d = "NSWE".indexOf(routes[r].charAt(0));
			int		n = routes[r].charAt(2) - '0';
			int		ny = y;
			int		nx = x;
			boolean	ok = true;

			for (int k = 0; k < n; k++)
			{
				ny += dy[d];
				nx += dx[d];
				if (ny < 0 || ny >= h || nx < 0 || nx >= w || park[ny].charAt(nx) == 'X')
				{
					ok = false;
					break;
				}
			}
			if (ok)
			{
				y = ny;
				x = nx;
			}
		}
		return (new int[]{y, x});
	}
}

//함수 solution(park, routes):
//    dy ← {-1, 1, 0, 0}, dx ← {0, 0, -1, 1}   // N, S, W, E 순서의 한 칸 이동량
//    h ← park 줄 수, w ← park[0] 길이
//
//    모든 칸 (i, j)를 돌면서 'S'면 (y, x) ← (i, j)
//
//    routes의 각 명령에 대해:
//        d ← "NSWE"에서 명령[0]의 위치
//        n ← 명령[2] - '0'              // n은 1~9라 한 자리 → 문자 빼기로 숫자 변환
//        (ny, nx) ← (y, x)              // 임시 좌표로 미리 가 보기
//        ok ← 참
//        n번 반복:
//            (ny, nx) += (dy[d], dx[d])
//            공원 밖이거나 'X' 이면:      // 범위 검사가 먼저여야 charAt 예외 안 남
//                ok ← 거짓, 반복 중단
//        만약 ok 이면:
//            (y, x) ← (ny, nx)          // 끝까지 통과했을 때만 실제 이동
//
//    [y, x] 반환
