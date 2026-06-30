import axios from 'axios';
export const api=axios.create({baseURL:import.meta.env.VITE_API_URL??'/api'});
api.interceptors.request.use(c=>{const token=localStorage.getItem('token');if(token)c.headers.Authorization=`Bearer ${token}`;return c});
api.interceptors.response.use(r=>r,e=>{if(e.response?.status===401){localStorage.removeItem('token');if(location.pathname!='/login')location.href='/login'}return Promise.reject(e)});
export const errorMessage=(e:unknown)=>axios.isAxiosError(e)?(e.response?.data?.detail??e.message):'Error inesperado';
