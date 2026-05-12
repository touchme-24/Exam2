package scoremanager.main;

import java.util.ArrayList;
import java.util.List;

import bean.Subject;
import bean.Teacher;
import bean.TestListStudent;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;
@WebServlet("/TestList.action")
public class TestListAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

		// セッション取得
		HttpSession session = req.getSession();

		// ログインユーザー取得
		Teacher teacher = (Teacher) session.getAttribute("user");

		// 科目一覧取得
		SubjectDao subjectDao = new SubjectDao();

		List<Subject> subjectList =
				subjectDao.filter(teacher.getSchool().getCd());

		req.setAttribute("subjectList", subjectList);
		
		List<Integer> entYearSet = new ArrayList<>();

		entYearSet.add(2022);
		entYearSet.add(2023);
		entYearSet.add(2024);

		req.setAttribute("ent_year_set", entYearSet);



		List<String> classNumSet = new ArrayList<>();

		classNumSet.add("101");
		classNumSet.add("102");
		classNumSet.add("103");

		req.setAttribute("class_num_set", classNumSet);

		// 検索条件取得
		String entYearStr = req.getParameter("f1");
		String classNum = req.getParameter("f2");
		String subjectCd = req.getParameter("subject");
		String countStr = req.getParameter("count");

		// 検索条件が入力されている場合のみ検索
		if (entYearStr != null && !entYearStr.equals("")
				&& classNum != null && !classNum.equals("")
				&& subjectCd != null && !subjectCd.equals("")
				&& countStr != null && !countStr.equals("")) {

			int entYear = Integer.parseInt(entYearStr);
			int count = Integer.parseInt(countStr);

			// DAO
			TestDao dao = new TestDao();

			// 検索実行
			List<TestListStudent> list =
					dao.filter(
							teacher.getSchool().getCd(),
							entYear,
							classNum,
							subjectCd,
							count
					);

			req.setAttribute("list", list);
		}

		// JSPへ
		req.getRequestDispatcher("/scoremanager/main/test_list.jsp")
				.forward(req, res);
	}
}
