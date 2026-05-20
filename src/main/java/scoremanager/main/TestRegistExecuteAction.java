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

@WebServlet("/TestRegistExecute.action")
public class TestRegistExecuteAction extends Action {
	@Override
	public void execute(
			HttpServletRequest req, 
			HttpServletResponse res
			) throws Exception {
				
				HttpSession session = req.getSession();

				Teacher teacher =
						(Teacher)session.getAttribute("user");
				String[] studentNos = 
						req.getParameterValues("studentNo");
				
				String subjectCd = 
						req.getParameter("subject");
				
				int count = 
						Integer.parseInt(
								req.getParameter("count"));
				
				TestDao dao = new TestDao();
				
				for(String no : studentNos) {
					String pointStr =
							req.getParameter("point_" + no);
					
					if (pointStr == null || pointStr.equals("")) {
						continue;
					}
					
					int point = 
							Integer.parseInt(pointStr);
					
					if(point < 0 || point > 100){

						req.setAttribute(
								"error",
								"0～100の範囲で入力してください"
						);

						List<TestListStudent> list =
								dao.filter(
										teacher.getSchool().getCd(),
										Integer.parseInt(req.getParameter("f1")),
										req.getParameter("f2"),
										subjectCd,
										count
								);

						req.setAttribute("list", list);
						
						// 科目一覧
						SubjectDao subjectDao = new SubjectDao();
						
						List<Subject> subjectList =
								subjectDao.filter(
										teacher.getSchool().getCd()
								);
						
						req.setAttribute("subjectList", subjectList);
						
						// 入学年度
						List<Integer> entYearSet = new ArrayList<>();
						
						entYearSet.add(2022);
						entYearSet.add(2023);
						entYearSet.add(2024);
						
						req.setAttribute("ent_year_set", entYearSet);
						
						// クラス
						List<String> classNumSet = new ArrayList<>();
						
						classNumSet.add("101");
						classNumSet.add("102");
						classNumSet.add("103");
						
						req.setAttribute("class_num_set", classNumSet);
						
						req.getRequestDispatcher(
								"/scoremanager/main/test_list.jsp"
						).forward(req, res);
						
						return;
					}
					
					dao.update(
							no,
							teacher.getSchool().getCd(),
							subjectCd,
							count,
							point
					);
				}
				res.sendRedirect("TestList.action");
		
	}
	

}
