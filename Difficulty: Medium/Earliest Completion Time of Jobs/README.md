<h2><a href="https://www.geeksforgeeks.org/problems/minimum-time-taken-by-each-job-to-be-completed-given-by-a-directed-acyclic-graph/1">Earliest Completion Time of Jobs</a></h2><h3>Difficulty Level : Difficulty: Medium</h3><hr><div class="problems_problem_content__Xm_eO" style="--text-color: var(--problem-text-color);"><p><span style="font-size: 14pt;">Given a Directed Acyclic Graph (DAG) with V jobs numbered from <strong>1</strong> to <strong>V</strong> and a 2D array <strong>edges[][]</strong>, where each edge [u, v] represents a dependency indicating that job v can start only after job u is completed, find the earliest completion time of each job.</span></p><p><span style="font-size: 14pt;">Each job takes exactly one unit of time to complete, and any number of jobs can be executed simultaneously if all their dependencies are satisfied.</span></p><p><span style="font-size: 14pt;">Return an array of size V containing the earliest completion times of jobs 1 to V in order.</span></p><p><strong><span style="font-size: 18px;">Examples:</span></strong></p><pre><span style="font-size: 18px;"><strong style="font-size: 18px;">Input: </strong><span style="font-size: 18px;">V = 10, edges[][] = [[1, 3], [1, 4], [1, 5], [2, 4], [2, 8], [2, 9], [3, 6], [4, 6], [4, 8], [5, 8], [6, 7], [7, 8], [8, 10]]
</span><strong style="font-size: 18px;">Output: </strong><span style="font-size: 18px;">[1, 1, 2, 2, 2, 3, 4, 5, 2, 6]
</span><strong style="font-size: 18px;">Explanation:</strong><span style="font-size: 18px;">
Jobs 1 and 2 have no prerequisites, so they complete at time 1.
Jobs 3, 4, 5, and 9 can start only after their prerequisites are completed, so they complete at time 2.
Job 6 depends on jobs 3 and 4, so it completes at time 3.
Job 7 depends on job 6, so it completes at time 4.
Job 8 depends on jobs 2, 4, 5, and 7. Since job 7 finishes last (at time 4), job 8 completes at time 5.
Job 10 depends on job 8, so it completes at time 6.<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/930466/Web/Other/blobid0_1782986746.png" width="338" height="247"><br></span></span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>V</span><span style="font-size: 18px;"> = 7, edges[][] = [[1, 2], [2, 3], [2, 4], [2, 5], [3, 6], [4, 6], [5, 7]]
<strong>Output: </strong>[1, 2, 3, 3, 3, 4, 4]
<strong>Explanation:</strong>
Job 1 has no prerequisite, so it completes at time 1.
Job 2 depends on job 1, so it completes at time 2.
Jobs 3, 4, and 5 depend on job 2, so they complete at time 3.
Job 6 depends on jobs 3 and 4, so it completes at time 4.
Job 7 depends on job 5, so it also completes at time 4.<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/930466/Web/Other/blobid1_1782986763.png" width="198" height="222"><br></span></pre></div><br><p><span style=font-size:18px><strong>Topic Tags : </strong><br><code>Graph</code>&nbsp;<code>Topological Sort</code>&nbsp;