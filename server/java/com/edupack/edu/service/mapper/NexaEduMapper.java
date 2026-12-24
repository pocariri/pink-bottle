package com.edupack.edu.service.mapper;

import java.util.List;
import java.util.Map;

import com.edupack.edu.vo.NexaEduVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

@Mapper
public interface NexaEduMapper {

	List<Map<String, Object>> getEmpList();

	List<Map<String, Object>> getEmpListParam1(String sDeptCd);

	List<Map<String, Object>> getEmpListParam2(NexaEduVO searchVO);

	List<Map<String, Object>> getEmpListParamDs(Map<String, String> searchMap);

	int checkId(String empId);

	List<Map<String, Object>> getDeptList();

	List<Map<String, Object>> getPosList();

	void insertEmp(Map<String, Object> rowData);

	void updateEmp(Map<String, Object> rowData);

	void deleteEmp(Map<String, Object> rowData);

	void insertMember(Map<String, Object> rowData);

	void selectMember(List<Map<String, Object>> selectList);

	List<Map<String, Object>> selectMember();

	void updateMember(Map<String, Object> rowData);

	void deleteMember(Map<String, Object> rowData);

	int check(String empId);

	List<Map<String, Object>> memberLogin(Map<String, String> searchMap);

	int check_email(String empEmail);

	List<Map<String, Object>> findId(Map<String, String> searchMap);

	List<Map<String, Object>> findPw(Map<String, String> searchMap);

	List<Map<String, Object>> getProduct(Map<String, String> searchMap);

	List<Map<String, Object>> selectPagingProduct(Map<String, String> searchMap);

	List<Map<String, Object>> getBrandProduct(Map<String, String> searchMap);

	void insertProduct(Map<String, Object> rowData);

	void updateProduct(Map<String, Object> rowData);

	void deleteProduct(Map<String, Object> rowData);

	List<Map<String, Object>> getAllProduct(Map<String, String> searchMap);

	List<Map<String, Object>> getSearchProduct(Map<String, String> searchMap);

	void insertPurchase(Map<String, Object> rowData);

	List<Map<String, Object>> getPurchase(Map<String, String> searchMap);

	void updateStock(Map<String, Object> rowData);

	void updatePurchase(Map<String, Object> rowData);

	List<Map<String, Object>> getMyPurchase(Map<String, String> searchMap);

	List<Map<String, Object>> getAllPurchase(Map<String, String> searchMap);

	void insertReview(Map<String, Object> rowData);

	List<Map<String, Object>> getReview(Map<String, String> searchMap);

	void deletePurchase(Map<String, Object> rowData);

	void insertQna(Map<String, Object> rowData);

	List<Map<String, Object>> getQna(Map<String, String> searchMap);

	List<Map<String, Object>> getBrandQna(Map<String, String> searchMap);

	void updateQnaAnswer(Map<String, Object> rowData);

	List<Map<String, Object>> getMyQna(Map<String, String> searchMap);

	List<Map<String, Object>> getCustomer();

	List<Map<String, Object>> getSeller();

	void deleteCustomer(Map<String, Object> rowData);

	void deleteSeller(Map<String, Object> rowData);

	void insertWishlist(Map<String, Object> rowData);

	List<Map<String, Object>> getWishlist(Map<String, String> searchMap);

	List<Map<String, Object>> getAllwishlist(Map<String, String> searchMap);

	void deleteWishlist(Map<String, Object> rowData);

	void insertCart(Map<String, Object> rowData);

	List<Map<String, Object>> getCart(Map<String, String> searchMap);

	List<Map<String, Object>> getCartlist(Map<String, String> searchMap);

	void deleteCart(Map<String, Object> rowData);

	List<Map<String, Object>> getMoney(Map<String, String> searchMap);

	void updateCart(Map<String, Object> rowData);

	List<Map<String, Object>> getFinalCart(Map<String, String> searchMap);

	List<Map<String, Object>> getBrandMoney();
}
