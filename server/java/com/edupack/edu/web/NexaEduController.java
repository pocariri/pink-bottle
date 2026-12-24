package com.edupack.edu.web;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.WebApplicationContext;

import com.edupack.edu.service.NexaEduService;
import com.edupack.edu.vo.NexaEduVO;
import com.nexacro.uiadapter.spring.core.annotation.ParamDataSet;
import com.nexacro.uiadapter.spring.core.annotation.ParamVariable;
import com.nexacro.uiadapter.spring.core.data.NexacroResult;

@Controller
public class NexaEduController {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Resource
	private NexaEduService nexaEduService;
	@RequestMapping(value = "edu/getEmpList.do")
	public NexacroResult getEmpList() {
		
		log.debug("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
		log.debug("성공!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
		log.debug("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
		
		List<Map<String, Object>> resultData = nexaEduService.getEmpList();
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("out_emp", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getEmpListParam1.do")
	public NexacroResult getEmpListParam1(@ParamVariable(name="pDept") String sDeptCd) {
		
		List<Map<String, Object>> resultData = nexaEduService.getEmpListParam1(sDeptCd);
		NexacroResult result = new NexacroResult();
		result.addDataSet("out_emp", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getEmpListParam2.do")
	public NexacroResult getEmpListParam2(@ParamVariable(name="pDept") String sDeptCd, 
			                              @ParamVariable(name="pName") String sName) {
		
		NexaEduVO searchVO = new NexaEduVO();
		searchVO.setDeptCd(sDeptCd);
		searchVO.setFullName(sName);
		
//		Map<String, String> searchMap = new HashedMap();
//		searchMap.put("dept_cd",  sDeptCd)
//		searchMap.put("full_name",  sName)
		
		List<Map<String, Object>> resultData = nexaEduService.getEmpListParam2(searchVO);
		NexacroResult result = new NexacroResult();
		result.addDataSet("out_emp", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getEmpListParamDs.do")
	public NexacroResult getEmpListParamDs(@ParamDataSet(name="paramDs") Map<String, String> searchMap) {
		
		List<Map<String, Object>> resultData = nexaEduService.getEmpListParamDs(searchMap);
		NexacroResult result = new NexacroResult();
		result.addDataSet("out_emp", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getCodeList.do")
	public NexacroResult getCodeList() {
		
		List<Map<String, Object>> resultDept = nexaEduService.getDeptList();
		List<Map<String, Object>> resultPos = nexaEduService.getPosList();
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("out_dept", resultDept);
		result.addDataSet("out_pos", resultPos);
		return result;
	}
	
	@RequestMapping(value = "edu/checkId.do")
	public NexacroResult checkId(@ParamVariable(name="paramId") String empId) {
		
		int nCnt = nexaEduService.checkId(empId);
		
		NexacroResult result = new NexacroResult();
		result.addVariable("id_cnt", nCnt);
		return result;
	}
	
	@RequestMapping(value = "edu/saveEmp.do")
	public NexacroResult saveEmp(@ParamDataSet(name="in_emp") List<Map<String, Object>> saveList) { // 여러 개를 받아서 List Map
		
		nexaEduService.saveEmp(saveList);	// 저장은 반환 값이 없음
		
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/saveMember.do")
	public NexacroResult saveMember(@ParamDataSet(name="dsMember") List<Map<String, Object>> saveList) { 
		nexaEduService.saveMember(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/selectMember.do")
	public NexacroResult selectMember() {
		
		
		List<Map<String, Object>> resultData = nexaEduService.selectMember();
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsMember", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/check.do")
	public NexacroResult check(@ParamVariable(name="paramId") String empId) {
		
		int nCnt = nexaEduService.check(empId);
		
		NexacroResult result = new NexacroResult();
		result.addVariable("id_cnt", nCnt);
		return result;
	}
	
	@RequestMapping(value = "edu/memberLogin.do")
	public NexacroResult memberLogin(@ParamDataSet(name="dsLogin") Map<String, String> searchMap) {
		
		List<Map<String, Object>> resultData = nexaEduService.memberLogin(searchMap);
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsMember", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/check_email.do")
	public NexacroResult check_email(@ParamVariable(name="paramEmail") String empEmail) {
		
		int nCnt = nexaEduService.check_email(empEmail);
		
		NexacroResult result = new NexacroResult();
		result.addVariable("email_cnt", nCnt);
		return result;
	}
	
	@RequestMapping(value = "edu/findId.do")
	public NexacroResult findId(@ParamDataSet(name="dsMember") Map<String, String> searchMap) {
		
		List<Map<String, Object>> resultData = nexaEduService.findId(searchMap);
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsId", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/findPw.do")
	public NexacroResult findPw(@ParamDataSet(name="dsMember") Map<String, String> searchMap) {
		
		List<Map<String, Object>> resultData = nexaEduService.findPw(searchMap);
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsPw", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getProduct.do")
	public NexacroResult getProduct(@ParamDataSet(name="dsSearch") Map<String, String> searchMap) throws IOException {
		
		List<Map<String, Object>> resultList = nexaEduService.getProduct(searchMap);
		List<Map<String, Object>> resultList2 = nexaEduService.selectPagingProduct(searchMap);
		
		String filePath = getFilePath();
		
		for(int i=0;i<resultList.size(); i++) {
			File f = new File(filePath + "\\" +  resultList.get(i).get("PRODUCT_TITLE"));
			File f2 = new File(filePath + "\\" + resultList.get(i).get("PRODUCT_DETAIL"));
			FileInputStream in = null;
			if(f != null)   {
				try {
					in = new FileInputStream(f);
					ByteArrayOutputStream ImageData = new ByteArrayOutputStream();
					byte[] buffer = new byte[(int)f.length()];
					int bytes_read = 0; 
					
					while((bytes_read=in.read(buffer)) != -1)  {
						ImageData.write(buffer,0,bytes_read);
					}
					
					resultList.get(i).put("PRODUCT_IMAGE", ImageData.toByteArray());
					// resultDs.set(row, "filesize", ImageData.toByteArray().length);
				} catch (FileNotFoundException e) {
					log.debug("file Not Found"); 
				} finally {
					if(in != null)
					{
						in.close();
					}
				} 
			}
			
			if(f2 != null)   {
				try {
					in = new FileInputStream(f2);
					ByteArrayOutputStream ImageData = new ByteArrayOutputStream();
					byte[] buffer = new byte[(int)f2.length()];
					int bytes_read = 0; 
					
					while((bytes_read=in.read(buffer)) != -1)  {
						ImageData.write(buffer,0,bytes_read);
					}
					
					resultList.get(i).put("PRODUCT_DETAILIMAGE", ImageData.toByteArray());
					// resultDs.set(row, "filesize", ImageData.toByteArray().length);
				} catch (FileNotFoundException e) {
					log.debug("file Not Found"); 
				} finally {
					if(in != null)
					{
						in.close();
					}
				} 
			}
			
			resultList.get(i).put("PRODUCT_NUMBER", 0);
			resultList.get(i).put("PRODUCT_TOTALPRICE", 0);
		}
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsProduct", resultList);
		result.addDataSet("dsPagingInfo", resultList2);
		//result.addDataSet("dsAllProduct", resultList3);
		return result;
	}
	@Autowired
	private WebApplicationContext appContext;
	private String getFilePath() {
		String sRealPath = "http:\\localhost:8088\\edupack_egov\\upload_file\\Coffee\\productImage\\image";

		return sRealPath;
	}
	
	@RequestMapping(value = "edu/getBrandProduct.do")
	public NexacroResult getBrandProduct(@ParamDataSet(name="dsId") Map<String, String> searchMap) {
		log.debug("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
		log.debug("성공!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
		log.debug("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
		log.debug("받은 데이터: " + searchMap);  // 🔍 디버깅 로그 추가
		
		List<Map<String, Object>> resultData = nexaEduService.getBrandProduct(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsProduct", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/saveProduct.do")
	public NexacroResult saveProduct(@ParamDataSet(name="dsProduct") List<Map<String, Object>> saveList) { 
		nexaEduService.saveProduct(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getAllProduct.do")
	public NexacroResult getAllProduct(@ParamDataSet(name="dsSearch") Map<String, String> searchMap) throws IOException {
		
		List<Map<String, Object>> resultList = nexaEduService.getAllProduct(searchMap);
		
		String filePath = getFilePath();
		
		for(int i=0;i<resultList.size(); i++) {
			log.debug("@@@@@@@@@@@@@@@@@@############################" + resultList.get(i).get("PRODUCT_TITLE"));
			log.debug("@@@@@@@@@@@@@@@@@@############################" + resultList.get(i).get("PRODUCT_NAME"));
			log.debug("@@@@@@@@@@@@@@@@@@############################" + resultList.get(i).get("PRODUCT_DETAIL"));
			File f = new File(filePath + "\\" +  resultList.get(i).get("PRODUCT_TITLE"));
			File f2 = new File(filePath + "\\" + resultList.get(i).get("PRODUCT_DETAIL"));
			FileInputStream in = null;
			if(f != null)   {
				try {
					in = new FileInputStream(f);
					ByteArrayOutputStream ImageData = new ByteArrayOutputStream();
					byte[] buffer = new byte[(int)f.length()];
					int bytes_read = 0; 
					
					while((bytes_read=in.read(buffer)) != -1)  {
						ImageData.write(buffer,0,bytes_read);
					}
					
					resultList.get(i).put("PRODUCT_IMAGE", ImageData.toByteArray());
					// resultDs.set(row, "filesize", ImageData.toByteArray().length);
				} catch (FileNotFoundException e) {
					log.debug("file Not Found"); 
				} finally {
					if(in != null)
					{
						in.close();
					}
				} 
			}
			
			if(f2 != null)   {
				try {
					in = new FileInputStream(f2);
					ByteArrayOutputStream ImageData = new ByteArrayOutputStream();
					byte[] buffer = new byte[(int)f2.length()];
					int bytes_read = 0; 
					
					while((bytes_read=in.read(buffer)) != -1)  {
						ImageData.write(buffer,0,bytes_read);
					}
					
					resultList.get(i).put("PRODUCT_DETAILIMAGE", ImageData.toByteArray());
					// resultDs.set(row, "filesize", ImageData.toByteArray().length);
				} catch (FileNotFoundException e) {
					log.debug("file Not Found"); 
				} finally {
					if(in != null)
					{
						in.close();
					}
				} 
			}
			
			resultList.get(i).put("PRODUCT_NUMBER", 0);
			resultList.get(i).put("PRODUCT_TOTALPRICE", 0);
		}
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsFilter", resultList);
		return result;
	}
	
	@RequestMapping(value = "edu/getSearchProduct.do")
	public NexacroResult getSearchProduct(@ParamDataSet(name="dsSearch") Map<String, String> searchMap) throws IOException {
		
		List<Map<String, Object>> resultList = nexaEduService.getSearchProduct(searchMap);
		
		String filePath = getFilePath();
		
		for(int i=0;i<resultList.size(); i++) {
			log.debug("@@@@@@@@@@@@@@@@@@############################" + resultList.get(i).get("PRODUCT_TITLE"));
			log.debug("@@@@@@@@@@@@@@@@@@############################" + resultList.get(i).get("PRODUCT_NAME"));
			log.debug("@@@@@@@@@@@@@@@@@@############################" + resultList.get(i).get("PRODUCT_DETAIL"));
			File f = new File(filePath + "\\" +  resultList.get(i).get("PRODUCT_TITLE"));
			File f2 = new File(filePath + "\\" + resultList.get(i).get("PRODUCT_DETAIL"));
			FileInputStream in = null;
			if(f != null)   {
				try {
					in = new FileInputStream(f);
					ByteArrayOutputStream ImageData = new ByteArrayOutputStream();
					byte[] buffer = new byte[(int)f.length()];
					int bytes_read = 0; 
					
					while((bytes_read=in.read(buffer)) != -1)  {
						ImageData.write(buffer,0,bytes_read);
					}
					
					resultList.get(i).put("PRODUCT_IMAGE", ImageData.toByteArray());
					// resultDs.set(row, "filesize", ImageData.toByteArray().length);
				} catch (FileNotFoundException e) {
					log.debug("file Not Found"); 
				} finally {
					if(in != null)
					{
						in.close();
					}
				} 
			}
			
			if(f2 != null)   {
				try {
					in = new FileInputStream(f2);
					ByteArrayOutputStream ImageData = new ByteArrayOutputStream();
					byte[] buffer = new byte[(int)f2.length()];
					int bytes_read = 0; 
					
					while((bytes_read=in.read(buffer)) != -1)  {
						ImageData.write(buffer,0,bytes_read);
					}
					
					resultList.get(i).put("PRODUCT_DETAILIMAGE", ImageData.toByteArray());
					// resultDs.set(row, "filesize", ImageData.toByteArray().length);
				} catch (FileNotFoundException e) {
					log.debug("file Not Found"); 
				} finally {
					if(in != null)
					{
						in.close();
					}
				} 
			}
			
			resultList.get(i).put("PRODUCT_NUMBER", 0);
			resultList.get(i).put("PRODUCT_TOTALPRICE", 0);
		}
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsFilter", resultList);
		return result;
	}
	
	@RequestMapping(value = "edu/savePurchase.do")
	public NexacroResult savePurchase(@ParamDataSet(name="dsPurchase") List<Map<String, Object>> saveList) { 
		nexaEduService.savePurchase(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getPurchase.do")
	public NexacroResult getPurchase(@ParamDataSet(name="dsBrand") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getPurchase(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsPurchase", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/saveStock.do")
	public NexacroResult saveStock(@ParamDataSet(name="dsProduct") List<Map<String, Object>> saveList) { 
		nexaEduService.saveStock(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/purchaseComplete.do")
	public NexacroResult purchaseComplete(@ParamDataSet(name="dsPurchase") List<Map<String, Object>> saveList) { 
		nexaEduService.purchaseComplete(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getMyPurchase.do")
	public NexacroResult getMyPurchase(@ParamDataSet(name="dsId") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getMyPurchase(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsPurchase", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getAllPurchase.do")
	public NexacroResult getAllPurchase(@ParamDataSet(name="dsId") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getAllPurchase(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsAllPurchase", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/saveReview.do")
	public NexacroResult saveReview(@ParamDataSet(name="dsReview") List<Map<String, Object>> saveList) { 
		nexaEduService.saveReview(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getReview.do")
	public NexacroResult getReview(@ParamDataSet(name="dsProduct") Map<String, String> searchMap) {
		
		
		List<Map<String, Object>> resultData = nexaEduService.getReview(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsReview", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/cancelPurchase.do")
	public NexacroResult cancelPurchase(@ParamDataSet(name="dsPurchaseNo") List<Map<String, Object>> saveList) { 
		nexaEduService.cancelPurchase(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/saveQna.do")
	public NexacroResult saveQna(@ParamDataSet(name="dsQna") List<Map<String, Object>> saveList) { 
		nexaEduService.saveQna(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getQna.do")
	public NexacroResult getQna(@ParamDataSet(name="dsProduct") Map<String, String> searchMap) {
		
		
		List<Map<String, Object>> resultData = nexaEduService.getQna(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsQna", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getBrandQna.do")
	public NexacroResult getBrandQna(@ParamDataSet(name="dsBrand") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getBrandQna(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsQna", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/qnaAnswer.do")
	public NexacroResult qnaAnswer(@ParamDataSet(name="dsQna") List<Map<String, Object>> saveList) { 
		nexaEduService.qnaAnswer(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getMyQna.do")
	public NexacroResult getMyQna(@ParamDataSet(name="dsQnaNo") Map<String, String> searchMap) {
		
		
		List<Map<String, Object>> resultData = nexaEduService.getMyQna(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsQna", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getCustomer.do")
	public NexacroResult getCustomer() {
		List<Map<String, Object>> resultData = nexaEduService.getCustomer();
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsCustomer", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getSeller.do")
	public NexacroResult getSeller() {
		List<Map<String, Object>> resultData = nexaEduService.getSeller();
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsSeller", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/saveCustomer.do")
	public NexacroResult saveCustomer(@ParamDataSet(name="dsCustomer") List<Map<String, Object>> saveList) { 
		nexaEduService.saveCustomer(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/saveSeller.do")
	public NexacroResult saveSeller(@ParamDataSet(name="dsSeller") List<Map<String, Object>> saveList) { 
		nexaEduService.saveSeller(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/saveWishlist.do")
	public NexacroResult saveWishlist(@ParamDataSet(name="dsWishlist") List<Map<String, Object>> saveList) { 
		
		nexaEduService.saveWishlist(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getWishlist.do")
	public NexacroResult getWishlist(@ParamDataSet(name="dsProduct") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getWishlist(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsWishlist", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getAllwishlist.do")
	public NexacroResult getAllwishlist(@ParamDataSet(name="dsProduct") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getAllwishlist(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsWishlist", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/saveCart.do")
	public NexacroResult saveCart(@ParamDataSet(name="dsCart") List<Map<String, Object>> saveList) { 
		
		nexaEduService.saveCart(saveList); 
		NexacroResult result = new NexacroResult();
		return result;
	}
	
	@RequestMapping(value = "edu/getCart.do")
	public NexacroResult getCart(@ParamDataSet(name="dsInfo") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getCart(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsCart", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getCartlist.do")
	public NexacroResult getCartlist(@ParamDataSet(name="dsProduct") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getCartlist(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsCart", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getMoney.do")
	public NexacroResult getMoney(@ParamDataSet(name="dsMember") Map<String, String> searchMap) {
		
		List<Map<String, Object>> resultData = nexaEduService.getMoney(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsChart", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getFinalCart.do")
	public NexacroResult getFinalCart(@ParamDataSet(name="dsInfo") Map<String, String> searchMap) {
		List<Map<String, Object>> resultData = nexaEduService.getFinalCart(searchMap);
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsCart", resultData);
		return result;
	}
	
	@RequestMapping(value = "edu/getBrandMoney.do")
	public NexacroResult getBrandMoney() {
		List<Map<String, Object>> resultData = nexaEduService.getBrandMoney();
		
		NexacroResult result = new NexacroResult();
		result.addDataSet("dsChart", resultData);
		return result;
	}
}
	


