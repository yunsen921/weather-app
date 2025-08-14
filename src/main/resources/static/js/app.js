// 创建Vue实例
// 创建Vue实例
new Vue({
    el: '#app',
    data: {
        city: '',
        // 初始化为null，这样可以区分"未查询"和"查询有结果"
        weatherData: null,
        errorMsg: '',
        showError: false,
        isLoading: false
    },
    methods: {
        queryWeather() {
            this.showError = false;
            this.errorMsg = '';

            if (!this.city.trim()) {
                this.errorMsg = '请输入城市名';
                this.showError = true;
                return;
            }

            this.isLoading = true;
            axios.get(`/api/weather?city=${this.city}`)
                .then(response => {
                    this.weatherData = response.data;
                })
                .catch(error => {
                    this.errorMsg = '查询失败，请检查城市名是否正确';
                    this.showError = true;
                    this.weatherData = null; // 查询失败时重置
                })
                .finally(() => {
                    this.isLoading = false;
                });
        }
    }
});
