package com.edupack.edu.vo;

import java.util.List;
import java.util.Map;

public class NexaEduVO {

	private String deptCd;
	private String fullName;
	private List<Map<String, Object>> selectList;
	public String getDeptCd() {
		return deptCd;
	}
	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
}
