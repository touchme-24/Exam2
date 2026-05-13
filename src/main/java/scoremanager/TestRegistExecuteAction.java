package scoremanager;

import bean.Teacher;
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
