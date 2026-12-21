/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.aliyuncs.promotion.model.v20161220;

import com.aliyuncs.RpcAcsRequest;
import com.aliyuncs.http.MethodType;

/**
 * @author auto create
 * @version 
 */
public class SaveCodeCommonUseLogRequest extends RpcAcsRequest<SaveCodeCommonUseLogResponse> {
	   

	private Long codeId;

	private String usedScene;

	private String memo;

	private Long usedAliyunId;

	private String usedTime;
	public SaveCodeCommonUseLogRequest() {
		super("Promotion", "2016-12-20", "SaveCodeCommonUseLog", "hsf下线");
		setMethod(MethodType.POST);
	}

	public Long getCodeId() {
		return this.codeId;
	}

	public void setCodeId(Long codeId) {
		this.codeId = codeId;
		if(codeId != null){
			putQueryParameter("codeId", codeId.toString());
		}
	}

	public String getUsedScene() {
		return this.usedScene;
	}

	public void setUsedScene(String usedScene) {
		this.usedScene = usedScene;
		if(usedScene != null){
			putQueryParameter("usedScene", usedScene);
		}
	}

	public String getMemo() {
		return this.memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
		if(memo != null){
			putQueryParameter("memo", memo);
		}
	}

	public Long getUsedAliyunId() {
		return this.usedAliyunId;
	}

	public void setUsedAliyunId(Long usedAliyunId) {
		this.usedAliyunId = usedAliyunId;
		if(usedAliyunId != null){
			putQueryParameter("usedAliyunId", usedAliyunId.toString());
		}
	}

	public String getUsedTime() {
		return this.usedTime;
	}

	public void setUsedTime(String usedTime) {
		this.usedTime = usedTime;
		if(usedTime != null){
			putQueryParameter("usedTime", usedTime);
		}
	}

	@Override
	public Class<SaveCodeCommonUseLogResponse> getResponseClass() {
		return SaveCodeCommonUseLogResponse.class;
	}

}
