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

package com.aliyuncs.promotion.transform.v20161220;

import com.aliyuncs.promotion.model.v20161220.CheckCodeResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class CheckCodeResponseUnmarshaller {

	public static CheckCodeResponse unmarshall(CheckCodeResponse checkCodeResponse, UnmarshallerContext _ctx) {
		
		checkCodeResponse.setMsg(_ctx.stringValue("CheckCodeResponse.msg"));
		checkCodeResponse.setCode(_ctx.stringValue("CheckCodeResponse.code"));
		checkCodeResponse.setRestrictSingleUser(_ctx.integerValue("CheckCodeResponse.restrictSingleUser"));
		checkCodeResponse.setEffectiveTime(_ctx.stringValue("CheckCodeResponse.effectiveTime"));
		checkCodeResponse.setPromotionCode(_ctx.stringValue("CheckCodeResponse.promotionCode"));
		checkCodeResponse.setOwnerId(_ctx.longValue("CheckCodeResponse.ownerId"));
		checkCodeResponse.setRestrictAllUser(_ctx.integerValue("CheckCodeResponse.restrictAllUser"));
		checkCodeResponse.setActivityCode(_ctx.stringValue("CheckCodeResponse.activityCode"));
		checkCodeResponse.setOwnerHid(_ctx.longValue("CheckCodeResponse.ownerHid"));
		checkCodeResponse.setExpireTime(_ctx.stringValue("CheckCodeResponse.expireTime"));
		checkCodeResponse.setSuitableCrow(_ctx.integerValue("CheckCodeResponse.suitableCrow"));
		checkCodeResponse.setNiche(_ctx.integerValue("CheckCodeResponse.niche"));
		checkCodeResponse.setId(_ctx.integerValue("CheckCodeResponse.id"));
	 
	 	return checkCodeResponse;
	}
}