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
public class FindLatestUserCodeRequest extends RpcAcsRequest<FindLatestUserCodeResponse> {
	   

	private String definitionCode;

	private Long aliuid;
	public FindLatestUserCodeRequest() {
		super("Promotion", "2016-12-20", "FindLatestUserCode", "hsf下线");
		setMethod(MethodType.POST);
	}

	public String getDefinitionCode() {
		return this.definitionCode;
	}

	public void setDefinitionCode(String definitionCode) {
		this.definitionCode = definitionCode;
		if(definitionCode != null){
			putQueryParameter("definitionCode", definitionCode);
		}
	}

	public Long getAliuid() {
		return this.aliuid;
	}

	public void setAliuid(Long aliuid) {
		this.aliuid = aliuid;
		if(aliuid != null){
			putQueryParameter("aliuid", aliuid.toString());
		}
	}

	@Override
	public Class<FindLatestUserCodeResponse> getResponseClass() {
		return FindLatestUserCodeResponse.class;
	}

}
