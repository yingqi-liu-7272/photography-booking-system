<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
			>
			<el-form-item class="add-item" label="套餐名称" prop="taocanmingcheng">
				<el-input v-model="ruleForm.taocanmingcheng" 
					placeholder="套餐名称" clearable :disabled=" false  ||ro.taocanmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="封面" v-if="type!='cross' || (type=='cross' && !ro.fengmian)" prop="fengmian">
				<file-upload
					tip="点击上传封面"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:fileUrls="ruleForm.fengmian?ruleForm.fengmian:''"
					@change="fengmianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="封面" prop="fengmian">
				<img v-if="ruleForm.fengmian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.fengmian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.fengmian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item"  label="套餐类型" prop="taocanleixing">
				<el-select v-model="ruleForm.taocanleixing" placeholder="请选择套餐类型" :disabled=" false  ||ro.taocanleixing" >
					<el-option
						v-for="(item,index) in taocanleixingOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="套餐价格" prop="taocanjiage">
				<el-input v-model.number="ruleForm.taocanjiage" 
					placeholder="套餐价格" clearable :disabled=" false  ||ro.taocanjiage"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影日期" prop="sheyingriqi">
				<el-date-picker
					:disabled=" false  ||ro.sheyingriqi"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.sheyingriqi" 
					type="date"
					:picker-options="sheyingriqiPickerOptions"
					placeholder="摄影日期">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="摄影地点" prop="sheyingdidian">
				<el-input v-model="ruleForm.sheyingdidian" 
					placeholder="摄影地点" clearable :disabled=" false  ||ro.sheyingdidian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="发布时间" prop="fabushijian">
				<el-date-picker
					:disabled=" false  ||ro.fabushijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.fabushijian" 
					type="datetime"
					placeholder="发布时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="摄影师账号" prop="sheyingshizhanghao">
				<el-input v-model="ruleForm.sheyingshizhanghao" 
					placeholder="摄影师账号" clearable :disabled=" false  ||ro.sheyingshizhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影师姓名" prop="sheyingshixingming">
				<el-input v-model="ruleForm.sheyingshixingming" 
					placeholder="摄影师姓名" clearable :disabled=" false  ||ro.sheyingshixingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影师级别" prop="sheyingshijibie">
				<el-input v-model="ruleForm.sheyingshijibie" 
					placeholder="摄影师级别" clearable :disabled=" false  ||ro.sheyingshijibie"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影流程" prop="sheyingliucheng">
				<el-input
					type="textarea"
					:rows="8"
					placeholder="摄影流程"
					v-model="ruleForm.sheyingliucheng">
					</el-input>
			</el-form-item>
			<el-form-item class="add-item" label="摄影详情" prop="sheyingxiangqing">
				<editor 
					v-model="ruleForm.sheyingxiangqing" 
					class="editor" 
					myQuillEditor="sheyingxiangqing"
					action="file/upload">
				</editor>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont "></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont "></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					taocanmingcheng : false,
					fengmian : false,
					taocanleixing : false,
					taocanjiage : false,
					sheyingriqi : false,
					sheyingdidian : false,
					sheyingxiangqing : false,
					sheyingliucheng : false,
					fabushijian : false,
					sheyingshizhanghao : false,
					sheyingshixingming : false,
					sheyingshijibie : false,
					clicktime : false,
					clicknum : false,
					discussnum : false,
					storeupnum : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					taocanmingcheng: '',
					fengmian: '',
					taocanleixing: '',
					taocanjiage: '',
					sheyingriqi: '',
					sheyingdidian: '',
					sheyingxiangqing: '',
					sheyingliucheng: '',
					fabushijian: '',
					sheyingshizhanghao: '',
					sheyingshixingming: '',
					sheyingshijibie: '',
					clicktime: '',
					clicknum: '',
					discussnum: '',
					storeupnum: '',
				},
				taocanleixingOptions: [],

				// 只能选择今天之后日期
				sheyingriqiPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now();
					}
				},

				rules: {
					taocanmingcheng: [
						{ required: true, message: '套餐名称不能为空', trigger: 'blur' },
					],
					fengmian: [
						{ required: true, message: '封面不能为空', trigger: 'blur' },
					],
					taocanleixing: [
					],
					taocanjiage: [
						{ required: true, message: '套餐价格不能为空', trigger: 'blur' },
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					sheyingriqi: [
					],
					sheyingdidian: [
					],
					sheyingxiangqing: [
					],
					sheyingliucheng: [
					],
					fabushijian: [
					],
					sheyingshizhanghao: [
					],
					sheyingshixingming: [
					],
					sheyingshijibie: [
					],
					clicktime: [
					],
					clicknum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					discussnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					storeupnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
				},
				centerType: false,
			};
		},
		computed: {



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
			this.ruleForm.fabushijian = this.getCurDateTime()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='taocanmingcheng'){
							this.ruleForm.taocanmingcheng = obj[o];
							this.ro.taocanmingcheng = true;
							continue;
						}
						if(o=='fengmian'){
							this.ruleForm.fengmian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.fengmian = true;
							continue;
						}
						if(o=='taocanleixing'){
							this.ruleForm.taocanleixing = obj[o];
							this.ro.taocanleixing = true;
							continue;
						}
						if(o=='taocanjiage'){
							this.ruleForm.taocanjiage = obj[o];
							this.ro.taocanjiage = true;
							continue;
						}
						if(o=='sheyingriqi'){
							this.ruleForm.sheyingriqi = obj[o];
							this.ro.sheyingriqi = true;
							continue;
						}
						if(o=='sheyingdidian'){
							this.ruleForm.sheyingdidian = obj[o];
							this.ro.sheyingdidian = true;
							continue;
						}
						if(o=='sheyingxiangqing'){
							this.ruleForm.sheyingxiangqing = obj[o];
							this.ro.sheyingxiangqing = true;
							continue;
						}
						if(o=='sheyingliucheng'){
							this.ruleForm.sheyingliucheng = obj[o];
							this.ro.sheyingliucheng = true;
							continue;
						}
						if(o=='fabushijian'){
							this.ruleForm.fabushijian = obj[o];
							this.ro.fabushijian = true;
							continue;
						}
						if(o=='sheyingshizhanghao'){
							this.ruleForm.sheyingshizhanghao = obj[o];
							this.ro.sheyingshizhanghao = true;
							continue;
						}
						if(o=='sheyingshixingming'){
							this.ruleForm.sheyingshixingming = obj[o];
							this.ro.sheyingshixingming = true;
							continue;
						}
						if(o=='sheyingshijibie'){
							this.ruleForm.sheyingshijibie = obj[o];
							this.ro.sheyingshijibie = true;
							continue;
						}
						if(o=='clicktime'){
							this.ruleForm.clicktime = obj[o];
							this.ro.clicktime = true;
							continue;
						}
						if(o=='clicknum'){
							this.ruleForm.clicknum = obj[o];
							this.ro.clicknum = true;
							continue;
						}
						if(o=='discussnum'){
							this.ruleForm.discussnum = obj[o];
							this.ro.discussnum = true;
							continue;
						}
						if(o=='storeupnum'){
							this.ruleForm.storeupnum = obj[o];
							this.ro.storeupnum = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.sheyingshizhanghao!=''&&json.sheyingshizhanghao) || json.sheyingshizhanghao==0){
							this.ruleForm.sheyingshizhanghao = json.sheyingshizhanghao;
							this.ro.sheyingshizhanghao = true;
						}
						if((json.sheyingshixingming!=''&&json.sheyingshixingming) || json.sheyingshixingming==0){
							this.ruleForm.sheyingshixingming = json.sheyingshixingming;
							this.ro.sheyingshixingming = true;
						}
						if((json.sheyingshijibie!=''&&json.sheyingshijibie) || json.sheyingshijibie==0){
							this.ruleForm.sheyingshijibie = json.sheyingshijibie;
							this.ro.sheyingshijibie = true;
						}
					}
				});
				this.$http.get('option/taocanleixing/taocanleixing', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.taocanleixingOptions = res.data.data;
					}
				});

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit()
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			info() {
				this.$http.get(`sheyingtaocan/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}


						await this.$http.post(`sheyingtaocan/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			fengmianUploadChange(fileUrls) {
				this.ruleForm.fengmian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 0 0 20px;
		margin: 0px auto;
		color: #666;
		background: #fff;
		width: 1200px;
		font-size: 16px;
		position: relative;
		.add-update-form {
			margin: 20px 0 0;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				border-radius: 0px;
				padding: 0px 0 0;
				margin: 0 0 20px 0;
				background: #fff;
				border-color: #ddd;
				border-width:  0 0 1px;
				border-style: dashed;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #666;
					font-weight: 500;
					width: 180px;
					font-size: inherit;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 180px;
				}
				.el-input {
					width: auto;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: rgba(85, 85, 127, 1.0);
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: rgba(85, 85, 127, 1.0);
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: auto;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 10px;
					color: inherit;
					width: 100%;
					font-size: 16px;
					min-width: inherit !important;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor {
					width: auto;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload__tip {
					color: #888;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					min-height: 150px;
					min-width: 48%;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0px solid #ddd;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: auto;
					font-size: 16px;
					min-height: 150px;
					min-width: 50%;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: inherit;
					font-size: inherit;
				}
				/deep/ textarea::placeholder {
					color: inherit;
					font-size: inherit;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					min-height: 350px;
					border-color: #ccc;
					border-width: 0px;
					border-style: solid;
					height: auto;
				}
				.upload-img {
					object-fit: cover;
					width: 100px;
					height: 100px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 20px;
					margin: 0;
					color: #333;
					background: #475a8330;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 34px;
					height: 34px;
				}
				.viewBtn:hover {
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #333;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px 0;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 0px;
					padding: 0 24px 0 30px;
					margin: 0 20px 0 0;
					background: #fa710d;
					display: inline-block;
					width: auto;
					font-size: 16px;
					line-height: 44px;
					min-width: 120px;
					height: 44px;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.submitBtn:hover {
					color: #fff;
					.icon {
					}
					.text {
					}
				}
				.closeBtn {
					border: 0px solid #ddd;
					cursor: pointer;
					padding: 0 24px 0 30px;
					margin: 0 20px 0 0;
					color: #333;
					display: inline-block;
					font-size: 16px;
					line-height: 44px;
					border-radius: 0px;
					background: #e6cca6;
					width: auto;
					min-width: 120px;
					height: 44px;
					.icon {
						color: #fff;
					}
					.text {
						color: #333;
						text-align: center;
					}
				}
				.closeBtn:hover {
					color: #fff;
					.icon {
					}
					.text {
						color: #fff;
						text-align: center;
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
