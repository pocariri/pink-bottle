package com.edupack.edu.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.edupack.edu.service.NexaEduService;
import com.edupack.edu.service.mapper.NexaEduMapper;
import com.edupack.edu.vo.NexaEduVO;
import com.nexacro.java.xapi.data.DataSet;

@Service
public class NexaEduServiceImpl implements NexaEduService {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Resource
	NexaEduMapper nexaEduMapper;
	private Object orgUserId;
	@Override
	public List<Map<String, Object>> getEmpList() {		
		return nexaEduMapper.getEmpList();
	}
	@Override
	public List<Map<String, Object>> getEmpListParam1(String sDeptCd) {
		return nexaEduMapper.getEmpListParam1(sDeptCd);
	}
	@Override
	public List<Map<String, Object>> getEmpListParam2(NexaEduVO searchVO) {
		return nexaEduMapper.getEmpListParam2(searchVO);
	}
	@Override
	public List<Map<String, Object>> getEmpListParamDs(Map<String, String> searchMap) {
		return nexaEduMapper.getEmpListParamDs(searchMap);
	}
	@Override
	public List<Map<String, Object>> getDeptList() {
		return nexaEduMapper.getDeptList();
	}
	@Override
	public List<Map<String, Object>> getPosList() {
		return nexaEduMapper.getPosList();
	}
	@Override
	public int checkId(String empId) {
		return nexaEduMapper.checkId(empId);
	}
	@Override
	public void saveEmp(List<Map<String, Object>> saveList) {
		int nSize = saveList.size();   // 넥사크로의 rowcount
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			
			if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_INSERTED) {
				// insert sql
				nexaEduMapper.insertEmp(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_UPDATED) {
				Map orgData = (Map) rowData.get("DataSetSaveData");
				String orgEmpId = (String) orgData.get("EMPL_ID");
				rowData.put("ORG_EMPL_ID", orgEmpId);
				
				// update sql
				nexaEduMapper.updateEmp(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_DELETED) {
				// delete sql
				nexaEduMapper.deleteEmp(rowData);
			}
		}
	}
	
//	public void saveMember(List<Map<String, Object>> saveList)
//	{
//		Map<String, Object> rowData = saveList.get(0);
//		
//		// insert sql
//		nexaEduMapper.insertMember(rowData);
//	}
	
	@Override
	public List<Map<String, Object>> selectMember() {
		return nexaEduMapper.selectMember();
	}
	
	@Override
	public void saveMember(List<Map<String, Object>> saveList) {
		int nSize = saveList.size();   // 넥사크로의 rowcount
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			
			if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_INSERTED) {
				// insert sql
				nexaEduMapper.insertMember(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_UPDATED) {
//				Map orgData = (Map) rowData.get("DataSetSaveData");
//				String orgEmpId = (String) orgData.get("USER_ID");
//				rowData.put("ORG_USER_ID", orgUserId);
//				
				// update sql
				nexaEduMapper.updateMember(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_DELETED) {
				// delete sql
				nexaEduMapper.deleteMember(rowData);
			}
		}
	}
	@Override
	public int check(String empId) {
		// TODO Auto-generated method stub
		return nexaEduMapper.check(empId);
	}
	
	@Override
	public List<Map<String, Object>> memberLogin(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.memberLogin(searchMap);
	}
	@Override
	public int check_email(String empEmail) {
		// TODO Auto-generated method stub
		return nexaEduMapper.check_email(empEmail);
	}
	@Override
	public List<Map<String, Object>> findId(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.findId(searchMap);
	}
	@Override
	public List<Map<String, Object>> findPw(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.findPw(searchMap);
	}
	
	@Override
	public List<Map<String, Object>> getProduct(Map<String, String> searchMap) {
		return nexaEduMapper.getProduct(searchMap);
	}
	@Override
	public List<Map<String, Object>> selectPagingProduct(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.selectPagingProduct(searchMap);
	}
	
	@Override
	public List<Map<String, Object>> getBrandProduct(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getBrandProduct(searchMap);
	}
	@Override
	public void saveProduct(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();   // 넥사크로의 rowcount
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			
			if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_INSERTED) {
				// insert sql
				nexaEduMapper.insertProduct(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_UPDATED) {
//				Map orgData = (Map) rowData.get("DataSetSaveData");
//				String orgEmpId = (String) orgData.get("USER_ID");
//				rowData.put("ORG_USER_ID", orgUserId);
//				
				// update sql
				nexaEduMapper.updateProduct(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_DELETED) {
				// delete sql
				nexaEduMapper.deleteProduct(rowData);
			}
		}
	}
	@Override
	public List<Map<String, Object>> getAllProduct(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getAllProduct(searchMap);
	}
	@Override
	public List<Map<String, Object>> getSearchProduct(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getSearchProduct(searchMap);
	}
	@Override
	public void savePurchase(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();   // 넥사크로의 rowcount
		
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			nexaEduMapper.insertPurchase(rowData);
		}
	}
	@Override
	public List<Map<String, Object>> getPurchase(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getPurchase(searchMap);
	}
	@Override
	public void saveStock(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();
		
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);
			nexaEduMapper.updateStock(rowData);
		}
		
	}
	@Override
	public void purchaseComplete(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();
		
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);
			nexaEduMapper.updatePurchase(rowData);
		}
	}
	@Override
	public List<Map<String, Object>> getMyPurchase(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getMyPurchase(searchMap);
	}
	@Override
	public List<Map<String, Object>> getAllPurchase(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getAllPurchase(searchMap);
	}
	@Override
	public void saveReview(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();   // 넥사크로의 rowcount
		
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			nexaEduMapper.insertReview(rowData);
		}
	}
	@Override
	public List<Map<String, Object>> getReview(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getReview(searchMap);
	}
	@Override
	public void cancelPurchase(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();   // 넥사크로의 rowcount
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			nexaEduMapper.deletePurchase(rowData);
		}
	}
	@Override
	public void saveQna(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();   // 넥사크로의 rowcount
		
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			nexaEduMapper.insertQna(rowData);
		}
		
	}
	@Override
	public List<Map<String, Object>> getQna(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getQna(searchMap);
	}
	@Override
	public List<Map<String, Object>> getBrandQna(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getBrandQna(searchMap);
	}
	@Override
	public void qnaAnswer(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();
		
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);
			nexaEduMapper.updateQnaAnswer(rowData);
		}
	}
	@Override
	public List<Map<String, Object>> getMyQna(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getMyQna(searchMap);
	}
	@Override
	public List<Map<String, Object>> getCustomer() {
		// TODO Auto-generated method stub
		return nexaEduMapper.getCustomer();
	}
	@Override
	public List<Map<String, Object>> getSeller() {
		// TODO Auto-generated method stub
		return nexaEduMapper.getSeller();
	}
	@Override
	public void saveCustomer(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);
			nexaEduMapper.deleteCustomer(rowData);
		}
	}
	@Override
	public void saveSeller(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);
			nexaEduMapper.deleteSeller(rowData);
		}
	}
	@Override
	public void saveWishlist(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();   // 넥사크로의 rowcount
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);	// for문을 돌면서 map으로 하나씩 받음
			
			if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_INSERTED) {
				// insert sql
				nexaEduMapper.insertWishlist(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_UPDATED) {
//				Map orgData = (Map) rowData.get("DataSetSaveData");
//				String orgEmpId = (String) orgData.get("USER_ID");
//				rowData.put("ORG_USER_ID", orgUserId);
//				
				// update sql
				//nexaEduMapper.updateWishlist(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_DELETED) {
				log.debug("!!!!!!!!!!!!!!");
				// delete sql
				nexaEduMapper.deleteWishlist(rowData);
			}
		}
	}
	private void log(String string) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public List<Map<String, Object>> getWishlist(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getWishlist(searchMap);
	}
	@Override
	public List<Map<String, Object>> getAllwishlist(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getAllwishlist(searchMap);
	}
	@Override
	public void saveCart(List<Map<String, Object>> saveList) {
		// TODO Auto-generated method stub
		int nSize = saveList.size();
		for(int i = 0; i < nSize; i++) {
			Map<String, Object> rowData = saveList.get(i);
			
			if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_INSERTED) {
				nexaEduMapper.insertCart(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_UPDATED) {
				nexaEduMapper.updateCart(rowData);
			}
			else if((int)rowData.get("DataSetRowType") == DataSet.ROW_TYPE_DELETED) {
				nexaEduMapper.deleteCart(rowData);
			}
		}
	
	}
	@Override
	public List<Map<String, Object>> getCart(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getCart(searchMap);
	}
	@Override
	public List<Map<String, Object>> getCartlist(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getCartlist(searchMap);
	}
	@Override
	public List<Map<String, Object>> getMoney(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getMoney(searchMap);
	}
	@Override
	public List<Map<String, Object>> getFinalCart(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return nexaEduMapper.getFinalCart(searchMap);
	}
	@Override
	public List<Map<String, Object>> getBrandMoney() {
		// TODO Auto-generated method stub
		return nexaEduMapper.getBrandMoney();
	}
}
