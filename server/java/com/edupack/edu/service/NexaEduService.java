package com.edupack.edu.service;

import java.util.List;
import java.util.Map;

import com.edupack.edu.vo.NexaEduVO;
import com.nexacro.uiadapter.spring.core.annotation.ParamDataSet;
import com.nexacro.uiadapter.spring.core.data.NexacroResult;

public interface NexaEduService {

	List<Map<String, Object>> getEmpList();

	List<Map<String, Object>> getEmpListParam1(String sDeptCd);

	List<Map<String, Object>> getEmpListParam2(NexaEduVO searchVO);

	List<Map<String, Object>> getEmpListParamDs(Map<String, String> searchMap);

	List<Map<String, Object>> getDeptList();

	List<Map<String, Object>> getPosList();

	int checkId(String empId);

	void saveEmp(List<Map<String, Object>> saveList);
	
	void saveMember(List<Map<String, Object>> saveList);

	List<Map<String, Object>> selectMember();

	int check(String empId);

	List<Map<String, Object>> memberLogin(Map<String, String> searchMap);

	int check_email(String empEmail);

	List<Map<String, Object>> findId(Map<String, String> searchMap);

	List<Map<String, Object>> findPw(Map<String, String> searchMap);

	List<Map<String, Object>> getProduct(Map<String, String> searchMap);

	List<Map<String, Object>> selectPagingProduct(Map<String, String> searchMap);

	List<Map<String, Object>> getBrandProduct(Map<String, String> searchMap);

	void saveProduct(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getAllProduct(Map<String, String> searchMap);

	List<Map<String, Object>> getSearchProduct(Map<String, String> searchMap);

	void savePurchase(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getPurchase(Map<String, String> searchMap);

	void saveStock(List<Map<String, Object>> saveList);

	void purchaseComplete(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getMyPurchase(Map<String, String> searchMap);

	List<Map<String, Object>> getAllPurchase(Map<String, String> searchMap);

	void saveReview(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getReview(Map<String, String> searchMap);

	void cancelPurchase(List<Map<String, Object>> saveList);

	void saveQna(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getQna(Map<String, String> searchMap);

	List<Map<String, Object>> getBrandQna(Map<String, String> searchMap);

	void qnaAnswer(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getMyQna(Map<String, String> searchMap);

	List<Map<String, Object>> getCustomer();

	List<Map<String, Object>> getSeller();

	void saveCustomer(List<Map<String, Object>> saveList);

	void saveSeller(List<Map<String, Object>> saveList);

	void saveWishlist(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getWishlist(Map<String, String> searchMap);

	List<Map<String, Object>> getAllwishlist(Map<String, String> searchMap);

	void saveCart(List<Map<String, Object>> saveList);

	List<Map<String, Object>> getCart(Map<String, String> searchMap);

	List<Map<String, Object>> getCartlist(Map<String, String> searchMap);

	List<Map<String, Object>> getMoney(Map<String, String> searchMap);

	List<Map<String, Object>> getFinalCart(Map<String, String> searchMap);

	List<Map<String, Object>> getBrandMoney();	
}