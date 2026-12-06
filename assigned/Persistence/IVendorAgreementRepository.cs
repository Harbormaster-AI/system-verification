using assigned.Domain;
using assigned.Contracts;

namespace assigned.Persistence;

public interface IVendorAgreementRepository
{
    Task<VendorAgreement?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<VendorAgreement>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(VendorAgreement vendorAgreement, CancellationToken cancellationToken);
    Task UpdateAsync(VendorAgreement vendorAgreement, CancellationToken cancellationToken);
    Task DeleteAsync(VendorAgreement vendorAgreement, CancellationToken cancellationToken);


}
