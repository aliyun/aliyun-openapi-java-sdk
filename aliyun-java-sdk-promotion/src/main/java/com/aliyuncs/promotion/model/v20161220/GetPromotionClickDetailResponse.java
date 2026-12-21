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

import com.aliyuncs.AcsResponse;
import com.aliyuncs.promotion.transform.v20161220.GetPromotionClickDetailResponseUnmarshaller;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * @author auto create
 * @version 
 */
public class GetPromotionClickDetailResponse extends AcsResponse {

	private String msg;

	private String clickUrl;

	private Integer clickKey;

	private String code;

	private String eventName;

	private String niche;

	private String mediaType;

	private String media;

	private Integer id;

	private Integer clickType;

	public String getMsg() {
		return this.msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getClickUrl() {
		return this.clickUrl;
	}

	public void setClickUrl(String clickUrl) {
		this.clickUrl = clickUrl;
	}

	public Integer getClickKey() {
		return this.clickKey;
	}

	public void setClickKey(Integer clickKey) {
		this.clickKey = clickKey;
	}

	public String getCode() {
		return this.code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getEventName() {
		return this.eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public String getNiche() {
		return this.niche;
	}

	public void setNiche(String niche) {
		this.niche = niche;
	}

	public String getMediaType() {
		return this.mediaType;
	}

	public void setMediaType(String mediaType) {
		this.mediaType = mediaType;
	}

	public String getMedia() {
		return this.media;
	}

	public void setMedia(String media) {
		this.media = media;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getClickType() {
		return this.clickType;
	}

	public void setClickType(Integer clickType) {
		this.clickType = clickType;
	}

	@Override
	public GetPromotionClickDetailResponse getInstance(UnmarshallerContext context) {
		return	GetPromotionClickDetailResponseUnmarshaller.unmarshall(this, context);
	}
}
