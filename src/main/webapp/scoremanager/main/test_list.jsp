<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">

	<c:param name="title">
		得点管理システム
	</c:param>
	
	<c:param name="scripts"></c:param>
	
	<c:param name="content">
	
		<section class="me-4">
			
			<h2 class="h3 mb-3">成績参照</h2>

			<!-- 検索フォーム -->
			<form action="TestList.action" method="get">

				<label>入学年度</label>

				<select name="f1">
					<option value="">--</option>

					<c:forEach var="y" items="${ent_year_set}">
						<option value="${y}">
							${y}
						</option>
					</c:forEach>

				</select>

				<label>クラス</label>

				<select name="f2">
					<option value="">--</option>

					<c:forEach var="c" items="${class_num_set}">
						<option value="${c}">
							${c}
						</option>
					</c:forEach>

				</select>

				<label>科目</label>

				<select name="subject">
					<option value="">--</option>

					<c:forEach var="s" items="${subjectList}">
						<option value="${s.cd}">
							${s.name}
						</option>
					</c:forEach>

				</select>

				<label>回数</label>

				<select name="count">
					<option value="">--</option>
					<option value="1">1回</option>
					<option value="2">2回</option>
					<option value="3">3回</option>
				</select>

				<button type="submit">
					検索
				</button>

			</form>

			<br>

			<!-- エラーメッセージ -->
			<c:if test="${not empty error}">

				<p style="color: orange;">
					${error}
				</p>

			</c:if>

			<!-- 検索結果 -->
			<c:if test="${not empty list}">

				<form action="TestRegistExecute.action" method="post">

					<!-- 検索条件保持 -->
					<input type="hidden"
						name="f1"
						value="${param.f1}">

					<input type="hidden"
						name="f2"
						value="${param.f2}">

					<input type="hidden"
						name="subject"
						value="${param.subject}">

					<input type="hidden"
						name="count"
						value="${param.count}">

					<table border="1" class="table">

						<tr>
							<th>入学年度</th>
							<th>クラス</th>
							<th>学生番号</th>
							<th>氏名</th>
							<th>得点</th>
						</tr>
						
						<c:forEach var="s" items="${list}">
						
							<tr>
								<td>${s.entYear}</td>
								<td>${s.classNum}</td>
								<td>
									${s.no}
									<input type="hidden" name="studentNo" value="${s.no}">
								</td>
								
								<td>${s.name}</td>
								
								<td>
									<input type="text"
										name="point_${s.no}"
										value="${s.point}">
								</td>
								
							</tr>
							
						</c:forEach>
						
					</table>
					
					<button type="submit" class="btn btn-primary">
						登録して完了
					</button>
					
				</form>
				
			</c:if>
			
			<c:if test="${empty list}">
			
				<p>検索結果がありませんでした。</p>
				
			</c:if>
			
		</section>
		
	</c:param>
	
</c:import>